package se.ifmo.common.command;

import lombok.Getter;
import se.ifmo.common.command.api.Meta;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Singleton class used for command management.
 * <p>
 * Can store registered commands that can be further executed and can store meta information about any commands
 * (not event registered).
 * </p>
 */
@Getter
public class CommandRegistry {
    private static CommandRegistry instance;

    private final Map<String, Command> commands = new HashMap<>();

    private final Map<String, Meta.Body> metas = new HashMap<>();

    private CommandRegistry() {
    }

    /**
     * Method that returns instance of a class.
     * <p>
     * If instance is null it will create it. Otherwise, it'll return existing instance.
     * </p>
     *
     * @return {@code CommandRegistry} representing current instance.
     */
    public static CommandRegistry getInstance() {
        return instance == null ? instance = new CommandRegistry() : instance;
    }

    /**
     * Get all meta information of a command.
     */
    public Meta.Body getMeta(String commandName) {
        return metas.get(commandName);
    }

    /**
     * Retrieve registered command.
     */
    public Command getCommand(String commandName) {
        return commands.get(commandName);
    }

    /**
     * Register command.
     */
    public void registerCommand(Command command) {
        metas.put(command.getName(), new Meta.Body(command));
        commands.put(command.getName(), command);
    }

    /**
     * Fill all meta information.
     */
    public void fillMeta(List<Meta> metas) {
        for (Meta meta : metas) {
            this.metas.put(meta.commandName(), meta.body());
        }
    }
}
