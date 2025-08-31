package se.ifmo.server.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.model.MusicBand;
import se.ifmo.server.collection.CollectionManager;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * Command that used for retrieving all information about current collection.
 */
public class Info extends Command {
    public Info() {
        super("info", "Shows information about collection (type, size, init date, etc.)",
                "info");
    }

    /**
     * {@inheritDoc}
     * <p>
     * Retrieves next information:
     * <ul>
     *     <li>Type</li>
     *     <li>Data structure</li>
     *     <li>Size</li>
     *     <li>Init date</li>
     * </ul>
     */
    @Override
    public Callback run(Request.Body body) {
        String info = String.format("""
                        Type: %s
                        Data structure: %s
                        Size: %d
                        Initialization date: %s
                        """,
                MusicBand.class,
                CollectionManager.getInstance().getCollection().getClass().getSimpleName(),
                CollectionManager.getInstance().getCollection().size(),
                CollectionManager.getInstance().getInitTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        );
        return new Callback(new ArrayList<>(), info);
    }
}
