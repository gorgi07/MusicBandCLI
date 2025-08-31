package se.ifmo.server.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.model.MusicBand;
import se.ifmo.server.collection.CollectionManager;

import java.util.ArrayList;

/**
 * Command that used for retrieving all elements from collection.
 */
public class Show extends Command {
    public Show() {
        super("show", "Show current collection", "show");
    }

    /**
     * {@inheritDoc}
     * <p>
     * Retrieves all elements from collection sorted by default.
     */
    @Override
    public Callback run(Request.Body body) {
        ArrayList<MusicBand> bands = CollectionManager.getInstance().getCollection();
        String message = bands.isEmpty() ? "Collection is empty" : "Current collection: ";
        return new Callback(bands, message);
    }
}
