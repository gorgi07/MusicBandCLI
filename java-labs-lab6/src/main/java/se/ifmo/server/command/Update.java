package se.ifmo.server.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.command.annotation.RequiredArgs;
import se.ifmo.common.command.annotation.RequiredElem;
import se.ifmo.server.collection.CollectionManager;

/**
 * Command that used for updating element by its id.
 */
@RequiredElem
@RequiredArgs
public class Update extends Command {
    public Update() {
        super("update", "Updates existing element according to provided id", "update 8");
    }

    /**
     * {@inheritDoc}
     * Tries to find element by id, and if element exists - replaces if with provided element.
     */
    @Override
    public Callback run(Request.Body body) {
        try {
            long id = Long.parseLong(body.args()[0]);
            if (id < 1) return new Callback("Id must be greater than 0");

            boolean updated = CollectionManager.getInstance().update(id, body.elements().getFirst());

            if (!updated) {
                return new Callback("Failed to find element with id " + id);
            }

            return new Callback("Element with id " + id + " was updated");
        } catch (NumberFormatException e) {
            return new Callback("Provided argument is not a number");
        }
    }
}
