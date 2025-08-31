package se.ifmo.common.io.interfaces;

/**
 * A contract for all I/O handlers.
 * @param <T> type which will be handled.
 */
public interface IOHandler<T> {
    /**
     * Reads data.
     *
     * @return the data read or {@code null} if no data available.
     */
    T read();

    /**
     * Writes data.
     *
     * @param data to be written.
     */
    void write(T data);

    /**
     * Returns current state of handler, whether it's ready to retrieve useful information.
     *
     * @return state.
     */
    boolean ready();
}
