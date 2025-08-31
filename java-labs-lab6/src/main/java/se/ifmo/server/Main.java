package se.ifmo.server;

import ch.qos.logback.classic.Logger;
import org.slf4j.LoggerFactory;
import se.ifmo.common.command.CommandRegistry;
import se.ifmo.server.collection.CollectionManager;
import se.ifmo.server.command.*;
import se.ifmo.server.config.Config;
import se.ifmo.server.net.Server;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(Main.class.getSimpleName());

    public static void main(String[] args) {
        try {
            run(args);
        } catch (IllegalArgumentException e) {
            logger.error("Server shutdown: {}", e.getMessage());
        }
    }

    private static void run(String[] args) {
        initCollectionManager(args);
        registerCommands();

        int port;
        if (args.length > 1) {
            port = Integer.parseInt(args[1]);
        } else {
            port = 8080;
            logger.info("Using standard port 8080");
        }

        new Server(port).run();
    }

    private static void initCollectionManager(String[] args) {
        Config config;
        if (args == null || args.length == 0) {
            String baseFileName = "data.csv";
            Path path = Path.of(baseFileName);
            if (!Files.exists(path)) {
                createFile(path);
                logger.info("Created file: {}", baseFileName);
            }
            config = new Config(new String[]{baseFileName});
            logger.info("Using base config: {}", baseFileName);
        } else {
            config = new Config(args);
            logger.info("Using config: {}", config.getCollectionPath().toAbsolutePath());
        }

        CollectionManager.setConfig(config);
        CollectionManager.getInstance().load();
    }

    private static void createFile(Path path) {
        try {
            Files.createFile(path);
        } catch (IOException e) {
            logger.error("Failed to create file.", e);
            throw new RuntimeException("Failed to create file: " + e.getMessage());
        }
    }

    private static void registerCommands() {
        CommandRegistry registry = CommandRegistry.getInstance();

        registry.registerCommand(new Add());
        registry.registerCommand(new AddIfMax());
        registry.registerCommand(new Clear());
        registry.registerCommand(new GetMeta());
        registry.registerCommand(new Info());
        registry.registerCommand(new PrintAscendingGenre());
        registry.registerCommand(new PrintDescending());
        registry.registerCommand(new PrintDescendingLabel());
        registry.registerCommand(new Remove());
        registry.registerCommand(new RemoveLower());
        registry.registerCommand(new Show());
        registry.registerCommand(new Update());
    }
}
