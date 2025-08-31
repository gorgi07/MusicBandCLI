package se.ifmo.server;

import ch.qos.logback.classic.Logger;
import org.slf4j.LoggerFactory;
import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.command.CommandRegistry;
import se.ifmo.server.collection.id.IDGenerator;

/**
 * Singleton class for routing requests on server side.
 */
public class Router {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(Router.class.getSimpleName());
    private static Router instance;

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
     *
     * <p>
     * Sets unique id to all incoming elements using {@link IDGenerator}.
     * </p>
     *
     * @param req the request to be sent.
     * @return {@link Callback} representing the result of this operation.
     */
    public Callback route(Request req) {
        Command command = CommandRegistry.getInstance().getCommand(req.commandName());

        if (command == null) {
            return Callback.unknownCommand();
        }

        try {
            return command.run(req.body());
        } catch (RuntimeException e) {
            return new Callback("Error executing command.");
        }
    }
}
