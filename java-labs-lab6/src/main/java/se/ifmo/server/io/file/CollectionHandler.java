package se.ifmo.server.io.file;

import se.ifmo.common.io.interfaces.IOHandler;

import java.util.ArrayList;

/**
 * Wrapper for all collection handlers.
 * @param <T> collection type.
 */
public interface CollectionHandler<T> extends IOHandler<ArrayList<T>>, AutoCloseable {
}
