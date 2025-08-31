package se.ifmo.server.config;

import lombok.Getter;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Stores program config.
 * <p>
 * Stores collection path.
 * </p>
 */
@Getter
public class Config {
    private Path collectionPath;

    /**
     * Constructs new instance of {@code Config} with provided args.
     */
    public Config(String[] args) {
        parseArgs(args);
    }

    private void parseArgs(String[] args) {
        if (args == null || args.length == 0) {
            throw new IllegalArgumentException("No arguments given");
        }
        collectionPath = Paths.get(args[0]);
    }
}
