package se.ifmo.server.io.file.csv;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.SequenceWriter;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvParser;
import se.ifmo.common.io.file.FileHandler;
import se.ifmo.common.model.MusicBand;
import se.ifmo.server.io.file.CollectionHandler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * Handles CSV format of collection elements.
 */
public class CSVHandler implements CollectionHandler<MusicBand> {
    private final Path filePath;
    private final FileHandler fileHandler;

    /**
     * Constructs new instance of a handler.
     * @param filePath the path to the file.
     * @param append {@code append} field in the {@link FileHandler#FileHandler(Path, boolean)}} constructor.
     * @throws IOException if an I/O error occurred.
     */
    public CSVHandler(Path filePath, boolean append) throws IOException {
        this.filePath = filePath;
        fileHandler = new FileHandler(filePath, append);
    }

    @Override
    public ArrayList<MusicBand> read() {
        if (!Files.isReadable(filePath)) {
            System.err.println("File " + filePath.getFileName() + "is not readable");
            return new ArrayList<>();
        }

        CsvMapper mapper = new CsvMapper();
        mapper.findAndRegisterModules();
        mapper.registerModule(new StringSanitizerModule());
        mapper.configure(CsvParser.Feature.IGNORE_TRAILING_UNMAPPABLE, true);
        mapper.configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true);
        try (MappingIterator<MusicBand> it = mapper
                .readerFor(MusicBand.class)
                .with(mapper.schemaFor(MusicBand.class))
                .readValues(fileHandler.getFileReader())) {

            ArrayList<MusicBand> MusicBands = new ArrayList<>();
            int failedToRead = 0;
            while (it.hasNext()) {
                try {
                    MusicBand MusicBand = it.next();
                    MusicBands.add(MusicBand);
                } catch (Exception e) {
                    System.err.println("Error processing CSV line: " + e.getMessage());
                    failedToRead++;
                }
            }
            if (failedToRead > 0) {
                System.out.println(failedToRead + " lines with invalid data skipped, check ERROR_LOG file.");
            }
            return MusicBands;
        } catch (IOException e) {
            System.err.println("Something went wrong: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    @Override
    public void write(ArrayList<MusicBand> MusicBands) {
        if (!Files.isWritable(filePath)) {
            System.err.println("File " + filePath.getFileName() + "is not writable");
            return;
        }

        CsvMapper mapper = new CsvMapper();
        mapper.findAndRegisterModules();
        mapper.configure(SerializationFeature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS, true);
        try {
            SequenceWriter seqW = mapper.writerWithSchemaFor(MusicBand.class).writeValues(fileHandler.getFileOutputStream());
            for (var MusicBand : MusicBands) seqW.write(MusicBand);
        } catch (IOException e) {
            System.err.println("Error writing to CSV file: " + filePath.getFileName());
            System.err.println(e.getMessage());
        }
    }

    @Override
    public boolean ready() {
        return fileHandler.ready();
    }

    @Override
    public void close() throws IOException {
        fileHandler.close();
    }
}