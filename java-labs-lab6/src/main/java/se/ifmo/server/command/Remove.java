package se.ifmo.server.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.command.annotation.RequiredArgs;
import se.ifmo.server.collection.CollectionManager;

/**
 * Command that used for removing elements by its id.
 */
@RequiredArgs
public class Remove extends Command {
    public Remove() {
        super("remove_by_id", "Removes element from collection by its id", "remove 3");
    }


    /**
     * {@inheritDoc}
     * <p>
     * Tries to delete element by its id and tells whether deletion was successful.
     */
    @Override
    public Callback run(Request.Body body) {
        try {
            int id = Integer.parseInt(body.args()[0]);
            if (id < 1) return new Callback("Id must be greater than 0");

            boolean removed = CollectionManager.getInstance().remove(id);

            if (removed) {
                return new Callback("Successfully removed element with id " + id);
            }

            return new Callback("Failed to find element with id " + id);
        } catch (NumberFormatException e) {
            return new Callback("Provided argument is not a number");
        }
    }
}
