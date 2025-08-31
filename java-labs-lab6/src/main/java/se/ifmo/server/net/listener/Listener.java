package se.ifmo.server.net.listener;

/**
 * Contract for any type of listeners.
 */
public interface Listener extends AutoCloseable {
    void listen(int port);
}
