package se.ifmo.server.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.server.collection.CollectionManager;

/**
 * Command that clears current collection.
 */
public class Clear extends Command {
    public Clear() {
        super("clear", "Removes all elements from the collection", "clear");
    }

    /**
     * {@inheritDoc}
     * <p>
     * Clears current collection.
     */
    @Override
    public Callback run(Request.Body body) {
        CollectionManager.getInstance().clear();
        return new Callback("Collection was successfully cleared");
    }
}
