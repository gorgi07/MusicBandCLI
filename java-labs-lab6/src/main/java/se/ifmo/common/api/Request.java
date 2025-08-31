package se.ifmo.common.api;

import se.ifmo.common.model.MusicBand;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * {@code Record} which used as DTO for transferring arguments to a command.
 *
 * <p>
 * Has two separate parts: command name and body, so command can receive only {@code Request.Body} with only
 * useful information.
 * </p>
 *
 * @param commandName the provided name of a {@link se.ifmo.common.command.Command}.
 * @param body        the body of a {@code Request} representing command arguments.
 */
public record Request(String commandName, Body body) implements Serializable {
    @Serial
    private static final long serialVersionUID = 4097077704128027294L;
    /**
     * {@code Record} which used as DTO for storing command arguments.
     *
     * @param elements the elements provided.
     * @param args     the args provided.
     */
    public record Body(ArrayList<MusicBand> elements, String[] args) implements Serializable {
        public Body() {
            this(new ArrayList<>(), new String[]{});
        }
    }
}
