package se.ifmo.client.io.script;

import se.ifmo.common.io.interfaces.StringHandler;
import se.ifmo.common.io.file.FileHandler;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Implementation of {@link StringHandler} which used for handling script files.
 * Has closed output so handling files cannot be corrupted by interactive commands (such as add).
 */
public class ScriptHandler implements StringHandler, AutoCloseable {
    private final FileHandler fileHandler;

    /**
     * Opens file using {@link FileHandler}.
     * @param filePath to the handling file.
     * @throws IOException if I/O error occurred.
     */
    public ScriptHandler(Path filePath) throws IOException {
        this.fileHandler = new FileHandler(filePath, true);
    }

    /**
     * {@inheritDoc}
     * Calls {@link FileHandler#readln()}.
     */
    @Override
    public String readln() {
        return fileHandler.readln();
    }

    /**
     * {@inheritDoc}
     * Calls {@link FileHandler#read()}.
     */
    @Override
    public String read() {
        return fileHandler.read();
    }

    /**
     * Does nothing so file cannot be corrupted.
     */
    @Override
    public void write(String s) {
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
