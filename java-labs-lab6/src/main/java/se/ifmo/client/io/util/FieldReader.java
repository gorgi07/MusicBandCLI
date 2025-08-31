package se.ifmo.client.io.util;

import se.ifmo.common.io.interfaces.StringHandler;
import se.ifmo.common.model.MusicBand;

import java.io.IOException;
import java.util.function.BiConsumer;

/**
 * A utility reader for interactive retrieving of fields.
 *
 * <p>
 * Subsequent calls of {@link FieldReader#readField(String, BiConsumer)} exert influence only on the specified
 * instance of {@link MusicBand.MusicBandBuilder}.
 * </p>
 */
public class FieldReader {
    private final StringHandler handler;
    private final MusicBand.MusicBandBuilder builder;

    /**
     * @param handler the handler used for retrieving input and prompting.
     * @param builder the builder for setting up desired fields.
     */
    public FieldReader(StringHandler handler, MusicBand.MusicBandBuilder builder) {
        this.handler = handler;
        this.builder = builder;
    }

    /**
     * Retrieves next field from specified I/O endpoint.
     *
     * @param prompt the prompt to be written.
     * @param parser parser used for parsing input.
     * @throws IOException if an I/O error occurred.
     */
    public void readField(String prompt, BiConsumer<MusicBand.MusicBandBuilder, String> parser) throws IOException {
        while (true) {
            String input = handler.readln(prompt);
            if (input == null) {
                throw new IOException("Input has been closed.");
            }
            try {
                String trimmedInput = input.trim();
                parser.accept(builder, trimmedInput.isEmpty() ? null : trimmedInput);
                return;
            } catch (NumberFormatException e) {
                handler.write("Invalid field format: " + e.getMessage() + System.lineSeparator());
            } catch (IllegalArgumentException e) {
                handler.write("Invalid field: " + e.getMessage() + System.lineSeparator());
            } catch (IndexOutOfBoundsException e) {
                handler.write("Must be at least two fields." + System.lineSeparator());
            }
        }
    }
}
