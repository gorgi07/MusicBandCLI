package se.ifmo.server.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.model.MusicBand;
import se.ifmo.server.collection.CollectionManager;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Command that used for retrieving collection elements in descending order.
 */
public class PrintDescending extends Command {
    public PrintDescending() {
        super("print_descending", "Prints all elements of the collection in descending order (numberOfParticipants)",
                "print_descending");
    }

    /**
     * {@inheritDoc}
     * <p>
     * Retrieves all elements from collection and then sorts by descending.
     */
    @Override
    public Callback run(Request.Body body) {
        ArrayList<MusicBand> collection = CollectionManager.getInstance().getCollection();

        if (collection.isEmpty())
            return new Callback("Collection is empty");

        Collections.reverse(collection);
        return new Callback(collection, "Collection in descending order:");
    }
}
