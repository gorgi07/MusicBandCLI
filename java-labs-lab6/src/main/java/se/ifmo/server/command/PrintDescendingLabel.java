package se.ifmo.server.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.model.MusicBand;
import se.ifmo.server.collection.CollectionManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.stream.Collectors;

/**
 * Command that used for retrieving label fields ordered by descending.
 */
public class PrintDescendingLabel extends Command {
    public PrintDescendingLabel() {
        super("print_field_descending_label", "Prints label field of all elements by descending",
                "print_field_ascending_genre");
    }


    /**
     * {@inheritDoc}
     * <p>
     * Retrieves all elements from collection and return labels in descending order.
     */
    @Override
    public Callback run(Request.Body body) {
        ArrayList<MusicBand> collection = CollectionManager.getInstance().getCollection();
        return new Callback(collection.stream()
                .sorted(Comparator.comparing(MusicBand::getLabel).reversed())
                .map(band -> band.getId() + ": " + band.getLabel())
                .collect(Collectors.joining("\n")));
    }
}
