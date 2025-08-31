package se.ifmo.client.net;

import java.io.IOException;

/**
 * Contract which specifies methods for some sort of internet connection.
 */
public interface Connection extends AutoCloseable {

    /**
     * Send bytes to the host.
     *
     * @param data the data to be sent.
     * @throws IOException if an I/O error occurred.
     */
    void send(byte[] data) throws IOException;

    /**
     * Get data from the host.
     *
     * @return data retrieved.
     * @throws IOException if an I/O error occurred.
     */
    byte[] get() throws IOException;
}
