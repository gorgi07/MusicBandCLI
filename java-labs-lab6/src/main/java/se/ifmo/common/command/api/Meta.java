package se.ifmo.common.command.api;

import se.ifmo.common.command.Command;
import se.ifmo.common.command.annotation.RequiredArgs;
import se.ifmo.common.command.annotation.RequiredElem;

import java.io.Serial;
import java.io.Serializable;

/**
 * {@code Record} that used for storing all command meta information.
 *
 * @param commandName the name of a command.
 * @param body        the meta information of a command.
 */
public record Meta(String commandName, Meta.Body body) implements Serializable {
    @Serial
    private static final long serialVersionUID = -5910357624139743329L;

    private static int getArgCount(Command command) {
        if (command.getClass().isAnnotationPresent(RequiredArgs.class)) {
            return command.getClass().getAnnotation(RequiredArgs.class).count();
        }
        return 0;
    }

    private static int getElemCount(Command command) {
        if (command.getClass().isAnnotationPresent(RequiredElem.class)) {
            return command.getClass().getAnnotation(RequiredElem.class).count();
        }
        return 0;
    }

    /**
     * {@code Record} that represents all command's meta information.
     *
     * @param description the command description.
     * @param example     the example how to use command.
     * @param util        whether command is util.
     * @param argCount    how much arguments do command need.
     * @param elemCount   how much elements do command need.
     */
    public record Body(String description, String example, boolean isUtil, int argCount,
                       int elemCount) implements Serializable {
        public Body(Command command) {
            this(command.getShortDescription(), command.getExample(), command.isUtil(), getArgCount(command), getElemCount(command));
        }
    }
}
