package se.ifmo.client;

import io.vertx.core.impl.SerializableUtils;
import lombok.Setter;
import se.ifmo.client.command.History;
import se.ifmo.client.config.Config;
import se.ifmo.client.io.console.Console;
import se.ifmo.client.net.TCPConnection;
import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.command.CommandRegistry;
import se.ifmo.common.command.api.Meta;

import java.io.IOException;
import java.io.ObjectInputStream;

/**
 * Singleton class for routing requests on client side.
 */
public class Router {
    private static final int timeout = 5000;
    private static Router instance;
    @Setter
    private static Config config;

    private Router() {
    }

    /**
     * Method that returns instance of a class.
     * <p>
     * If instance is null it will create it. Otherwise, it'll return existing instance.
     * </p>
     *
     * @return {@code Router} representing current instance.
     */
    public static Router getInstance() {
        return instance == null ? instance = new Router() : instance;
    }

    /**
     * The {@code route(Request)} is responsible for routing requests to their {@link Command} based on command name.
     * If asking command is on client side - it will be executed locally, otherwise, if command was not found locally -
     * it will send {@code Request} to the host and wait for its response,
     *
     * @param req the request to be sent.
     * @return {@link Callback} representing the result of this operation.
     */
    public Callback route(Request req) {
        Command command = CommandRegistry.getInstance().getCommand(req.commandName());

        Callback callback;
        if (command != null) {
            callback = command.run(req.body());
        } else {
            try {
                callback = routeServer(req);
            } catch (Exception e) {
                callback = new Callback("Server side error");
            }
        }

        return callback;
    }

    private Callback routeServer(Request req) {
        Console console = new Console();
        while (true) {
            try {
                TCPConnection conn = new TCPConnection(config.getHostAddress());
                boolean sent = send(conn, req);
                /*Prevents duplication of requests: when we successfully sent request, but failed to get response,
                though request was successfully handled by server.
                */
                if (!sent) {
                    throw new IOException("Error sending request");
                }
                return loopGet(conn);
            } catch (IOException e) {
                console.writeln("Connection error, trying again");
                sleep();
            }
        }
    }

    private void sleep() {
        try {
            Thread.sleep(timeout);
        } catch (InterruptedException ignored) {
        }
    }

    private boolean send(TCPConnection conn, Request req) {
        try {
            conn.send(SerializableUtils.toBytes(req));
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private Callback loopGet(TCPConnection conn) throws IOException {
        while (conn.isConnected()) {
            try {
                return (Callback) SerializableUtils.fromBytes(conn.get(), ObjectInputStream::new);
            } catch (IOException ignored) {
            }
        }
        throw new IOException("Connection closed");
    }
}
