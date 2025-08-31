package se.ifmo.common.io.file;

import lombok.Getter;
import se.ifmo.common.io.interfaces.StringHandler;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Wrapper for {@link FileReader} and {@link FileOutputStream} for convenient work and decreasing amount
 * of boilerplate code.
 */
public class FileHandler implements StringHandler, AutoCloseable {
    protected final Path filePath;

    @Getter
    protected final FileReader fileReader;
    @Getter
    protected final FileOutputStream fileOutputStream;


    /**
     * Constructs new handler instance.
     * <p>
     * Firstly checks whether file exists, readable, writable, or whether it's regular file.
     * Then opens BOTH channel ({@link FileReader} and {@link FileOutputStream}).
     * </p>
     *
     * <p>
     * If {@code append} was {@code true} then file will be firstly cleared, so to read file specify {@code append}
     * as {@code false}.
     *
     * @param filePath the path to the file.
     * @param append   whether handler needs to append to the file.
     * @throws IOException if an I/O error occurred.
     */
    public FileHandler(Path filePath, boolean append) throws IOException {
        this.filePath = filePath;

        if (Files.notExists(filePath)) {
            throw new FileNotFoundException("File not found: " + filePath.getFileName());
        }

        if (!Files.isRegularFile(filePath)) {
            throw new IOException("File " + filePath.getFileName() + "is not a regular file");
        }

        if (!Files.isWritable(filePath)) {
            throw new IOException("File " + filePath.getFileName() + "is not writable");
        }

        if (!Files.isReadable(filePath)) {
            throw new IOException("File " + filePath.getFileName() + "is not readable");
        }

        fileReader = new FileReader(filePath.toFile());
        fileOutputStream = new FileOutputStream(filePath.toFile(), append);
    }

    @Override
    public String read() {
        return readUntil();
    }

    @Override
    public String readln() {
        return readUntil('\n');
    }

    private String readUntil(int... delim) {
        StringBuilder data = new StringBuilder();
        Set<Integer> delims = new HashSet<>();
        Arrays.stream(delim).forEach(delims::add);
        int nextChar;
        try {
            while ((nextChar = fileReader.read()) != -1) {
                data.append((char) nextChar);
                if (delims.contains(nextChar)) {
                    return data.toString();
                }
            }
            String content = data.toString();
            return content.isEmpty() ? null : content;
        } catch (IOException e) {
            System.err.println("Error reading file: " + filePath);
            System.err.println(e.getMessage());
            return null;
        }
    }

    @Override
    public void write(String data) {
        try {
            fileOutputStream.write(data.getBytes());
            fileOutputStream.flush();
        } catch (IOException e) {
            System.err.println("Error writing to file: " + filePath.getFileName());
            System.err.println(e.getMessage());
        }
    }

    @Override
    public boolean ready() {
        try {
            return fileReader.ready();
        } catch (IOException e) {
            return false;
        }
    }

    @Override
    public void close() throws IOException {
        fileReader.close();
        fileOutputStream.close();
    }
}
