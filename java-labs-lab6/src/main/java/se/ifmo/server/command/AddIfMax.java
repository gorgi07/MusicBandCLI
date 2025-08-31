package se.ifmo.server.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.command.annotation.RequiredElem;
import se.ifmo.common.model.MusicBand;
import se.ifmo.server.collection.CollectionManager;

import java.util.Comparator;

/**
 * Command that adds new element to the collection if it's the greatest.
 */
@RequiredElem
public class AddIfMax extends Command {
    public AddIfMax() {
        super("add_if_max", "Adds element to the collection if its greater than all elements (numberOfParticipants)",
                "add_if_max");
    }

    /**
     * {@inheritDoc}
     * <p>
     * Checks whether the element the greatest in collection and adds it.
     * Otherwise, corresponding callback sent.
     */
    @Override
    public Callback run(Request.Body body) {
        MusicBand maxElement = CollectionManager.getInstance().getCollection()
                .stream().max(Comparator.naturalOrder()).orElse(null);

        if (maxElement == null || maxElement.compareTo(body.elements().getFirst()) < 0) {
            CollectionManager.getInstance().add(body.elements().getFirst());
            return new Callback("Successfully added new band");
        }
        return new Callback("Provided element is not greater than all elements; failed to add");
    }
}
