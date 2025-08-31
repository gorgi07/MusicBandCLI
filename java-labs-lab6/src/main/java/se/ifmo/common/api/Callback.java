package se.ifmo.common.api;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * {@code Record} which used as DTO for transferring answers from server.
 *
 * @param collection the collection.
 * @param message    the message to be sent to command.
 */
public record Callback(List<?> collection, String message) implements Serializable {
    @Serial
    private static final long serialVersionUID = 5535432872754864663L;

    /**
     * Shortcut for {@code Callback(new ArrayList<>(), "")}.
     */
    public Callback() {
        this(new ArrayList<>(), "");
    }

    /**
     * Shortcut for {@code Callback(new ArrayList<>(), message)}.
     */
    public Callback(String message) {
        this(new ArrayList<>(), message);
    }

    /**
     * Shortcut for {@code Callback(collection, "")}.
     */
    public Callback(List<?> collection) {
        this(collection, "");
    }

    /**
     * Constructs {@code Callback} with message representing unknown command.
     */
    public static Callback unknownCommand() {
        return new Callback("Unknown command");
    }
}
