package se.ifmo.server.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.command.annotation.RequiredElem;
import se.ifmo.common.model.MusicBand;
import se.ifmo.server.collection.CollectionManager;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Command that used for deletion of elements that are lower than provided element.
 */
@RequiredElem
public class RemoveLower extends Command {
    public RemoveLower() {
        super("remove_lower", "Removes all elements that are lower than provided element",
                "remove_lower");
    }

    /**
     * {@inheritDoc}
     * <p>
     * Tries to delete all elements that are lower than provided.
     */
    @Override
    public Callback run(Request.Body body) {
        ArrayList<MusicBand> collection = CollectionManager.getInstance().getCollection();

        AtomicInteger count = new AtomicInteger();
        collection.forEach(band -> {
            if (band.compareTo(body.elements().getFirst()) < 0) {
                CollectionManager.getInstance().remove(band.getId());
                count.getAndIncrement();
            }
        });

        return new Callback("Successfully deleted " + count + " elements");
    }
}
