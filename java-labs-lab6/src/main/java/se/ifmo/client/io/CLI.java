package se.ifmo.client.io;

import se.ifmo.client.Router;
import se.ifmo.client.command.History;
import se.ifmo.client.io.console.Console;
import se.ifmo.client.io.exception.IllegalArgumentCountException;
import se.ifmo.client.io.util.BandReader;
import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.CommandRegistry;
import se.ifmo.common.command.api.Meta;
import se.ifmo.common.io.interfaces.StringHandler;
import se.ifmo.common.model.MusicBand;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * A command-line interface (CLI) for handling user input in an interactive console application.
 *
 * <p>
 * This class processes user commands by reading input through a specified {@link StringHandler} (by default, {@link Console}),
 * creating {@link Request} objects, and routing them via {@link Router} for execution. It supports parsing commands,
 * reading {@link MusicBand} objects, and displaying results or error messages to the console.
 * </p>
 */
public final class CLI implements Runnable {
    private static final Console console = new Console();
    private final StringHandler inputHandler;

    /**
     * Constructs a CLI instance with the default {@link Console} as the input handler.
     */
    public CLI() {
        this.inputHandler = console;
    }

    /**
     * Constructs a CLI instance with a custom {@link StringHandler} for reading input.
     *
     * @param inputHandler The handler for reading input from a source (e.g., console or file).
     * @throws IllegalArgumentException if the inputHandler is null.
     */
    public CLI(StringHandler inputHandler) throws IllegalArgumentException {
        if (inputHandler == null) {
            throw new IllegalArgumentException("Input handler cannot be null");
        }
        this.inputHandler = inputHandler;
    }

    /**
     * {@inheritDoc}
     * <p>
     * Begins handling input from specified endpoint.
     * Will work until the endpoint is closed.
     */
    @Override
    public void run() {
        while (true) {
            String input = inputHandler.readln("> ");
            if (input != null && !input.trim().isEmpty()) {
                handle(input);
            } else
                break;
        }
    }

    private void handle(String input) {
        try {
            Request req = makeRequest(input);

            Callback callback = handleRequest(req);

            parseCallback(callback);
            if (!callback.equals(Callback.unknownCommand()) && !isUtilCommand(req.commandName())) {
                History.addCommand(req.commandName());
            }
        } catch (IOException e) {
            console.writeln("Command has been interrupted");
        } catch (IllegalArgumentException e) {
            console.writeln(e.getMessage());
        }
    }

    private Callback handleRequest(Request req) {
        if (isUtilCommand(req.commandName())) {
            return Callback.unknownCommand();
        }

        return Router.getInstance().route(req);
    }

    private boolean isUtilCommand(String commandName) {
        Meta.Body meta = CommandRegistry.getInstance().getMeta(commandName);
        if (meta != null && meta.isUtil()) return true;
        return false;
    }

    private void parseCallback(Callback callback) {
        if (callback.message() != null && !callback.message().trim().isEmpty()) {
            console.writeln(callback.message());
        }
        if (callback.collection() != null && !callback.collection().isEmpty()) {
            callback.collection().stream().map(String::valueOf).forEach(console::writeln);
        }
    }

    private Request makeRequest(String input) throws IOException, IllegalArgumentCountException {
        String[] split = input.split("\\s+");
        String commandName = split[0];
        String[] args = Arrays.copyOfRange(split, 1, split.length);

        Meta.Body meta = CommandRegistry.getInstance().getMeta(commandName);
        if (meta != null && args.length < meta.argCount()) {
            throw new IllegalArgumentCountException("You must provide at least " + meta.argCount() + " arguments.");
        }

        ArrayList<MusicBand> bands = readBands(CommandRegistry.getInstance().getMeta(commandName));

        return new Request(commandName, new Request.Body(bands, args));
    }

    private ArrayList<MusicBand> readBands(Meta.Body body) throws IOException {
        if (body != null && body.elemCount() > 0) {
            ArrayList<MusicBand> bands = new ArrayList<>();
            BandReader bandReader = new BandReader(inputHandler);
            for (int i = 0; i < body.elemCount(); i++) {
                bands.add(bandReader.read());
            }
            return bands;
        }
        return new ArrayList<>();
    }
}
