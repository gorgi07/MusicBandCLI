package se.ifmo.server.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.model.MusicBand;
import se.ifmo.server.collection.CollectionManager;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

/**
 * Command that used for retrieving genre fields ordered by ascending.
 */
public class PrintAscendingGenre extends Command {
    public PrintAscendingGenre() {
        super("print_field_ascending_genre", "Prints genre field of all elements by ascending",
                "print_field_ascending_genre");
    }

    /**
     * {@inheritDoc}
     * <p>
     * Retrieves all elements from collection and return genres in ascending order.
     */
    @Override
    public Callback run(Request.Body body) {
        ArrayList<MusicBand> collection = CollectionManager.getInstance().getCollection();
        return new Callback(collection.stream()
                .sorted(Comparator.comparing(
                        MusicBand::getGenre,
                        Comparator.nullsFirst(Comparator.naturalOrder())))
                .map(band -> band.getId() + ": " + band.getGenre())
                .collect(Collectors.joining("\n")));
    }
}
