package se.ifmo.common.command;

import lombok.Getter;
import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;

/**
 * {@code Abstract} class representing a command.
 *
 * <p>
 * Holds name, description, example, and whether command is util.
 * </p>
 */
@Getter
public abstract class Command {
    private final String name;

    private final String shortDescription;
    private final String example;

    private final boolean util;

    /**
     * Constructs command with all attributes specified.
     * Sets {@code util} field as {@code false}.
     *
     * @param name             the name of the command.
     * @param shortDescription the description of the command.
     * @param example          the example how command can be used.
     */
    protected Command(String name, String shortDescription, String example) {
        this.name = name;
        this.shortDescription = shortDescription;
        this.example = example;
        this.util = false;
    }

    /**
     * Constructs command with all attributes specified.
     * Sets {@code util} field as {@code false}.
     *
     * @param name             the name of the command.
     * @param shortDescription the description of the command.
     * @param example          the example how command can be used.
     */
    protected Command(String name, String shortDescription, String example, boolean util) {
        this.name = name;
        this.shortDescription = shortDescription;
        this.example = example;
        this.util = util;
    }

    /**
     * Execute a command with specified {@link Request.Body}.
     *
     * @param body the body which contains all command arguments.
     * @return {@link Callback} representing the result of a command.
     */
    public abstract Callback run(Request.Body body);
}
