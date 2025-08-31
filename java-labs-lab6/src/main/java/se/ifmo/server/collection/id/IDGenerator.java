package se.ifmo.server.collection.id;

import se.ifmo.common.model.MusicBand;
import se.ifmo.server.collection.CollectionManager;

/**
 * Singleton class used for unique ID generation.
 *
 * <p>
 * Next id will be more by one than maximum id in the current collection.
 * </p>
 */
public class IDGenerator {
    private static IDGenerator instance;

    private Long id;

    private IDGenerator() {
        id = CollectionManager.getInstance().getCollection()
                .stream()
                .map(MusicBand::getId)
                .max(Long::compareTo)
                .orElse(0L) + 1;
    }

    /**
     * Method that returns instance of a class.
     * <p>
     * If instance is null it will create it. Otherwise, it'll return existing instance.
     * </p>
     *
     * @return {@code IdGenerator} representing current instance.
     */
    public static IDGenerator getInstance() {
        if (instance == null) {
            instance = new IDGenerator();
        }
        return instance;
    }

    /**
     * Generate next unique id.
     *
     * @return next {@link Long} id.
     */
    public Long generateID() {
        return id++;
    }
}
