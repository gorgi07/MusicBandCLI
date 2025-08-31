package se.ifmo.client.command;

import se.ifmo.client.io.CLI;
import se.ifmo.client.io.script.ScriptHandler;
import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.command.annotation.RequiredArgs;
import se.ifmo.common.io.interfaces.StringHandler;

import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

/**
 * Command that executes next script.
 * <p>
 * Stores all running scripts to prevent endless recursion.
 */
@RequiredArgs
public class ExecuteScript extends Command {
    private static final Set<Path> scripts = new HashSet<>();

    public ExecuteScript() {
        super("execute_script", "Executes script from file", "execute_script ./path/to/file.txt");
    }

    /**
     * {@inheritDoc}
     * <p>
     * Checks whether {@link Path} if valid, then whether the same file is running.
     * At the end it creates another {@link CLI} using {@link CLI#CLI(StringHandler)} with {@link ScriptHandler} as its
     * argument.
     */
    @Override
    public Callback run(Request.Body req) {
        Path path = getPath(req.args());

        if (path == null) {
            return new Callback("Invalid path to file");
        }

        if (scripts.contains(path)) {
            return new Callback("Already running script from file: " + path.getFileName());
        }

        try (ScriptHandler fileHandler = new ScriptHandler(path)) {
            scripts.add(path);
            new CLI(fileHandler).run();
            scripts.remove(path);
        } catch (IOException e) {
            return new Callback("Error executing script: " + e.getMessage());
        }
        return new Callback("Script executed successfully");
    }

    private Path getPath(String[] args) {
        try {
            return Path.of(args[0]);
        } catch (InvalidPathException e) {
            return null;
        }
    }
}
