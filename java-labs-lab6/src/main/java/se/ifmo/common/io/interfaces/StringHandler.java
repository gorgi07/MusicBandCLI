package se.ifmo.common.io.interfaces;

/**
 * Contract for handling {@link String} data pieces.
 * Provides methods to work with lines.
 */
public interface StringHandler extends IOHandler<String> {
    /**
     * Write next piece of data until and finish it with line separator.
     */
    default void writeln(String data) {
        write(data + System.lineSeparator());
    }

    /**
     * Perform {@link StringHandler#write(Object)} first and then return result of {@link StringHandler#readln()}.
     */
    default String readln(String prompt) {
        write(prompt);
        return readln();
    }

    /**
     * Reads until {@code '\n'} is encountered.
     * @return next piece of data retrieved.
     */
    String readln();
}
