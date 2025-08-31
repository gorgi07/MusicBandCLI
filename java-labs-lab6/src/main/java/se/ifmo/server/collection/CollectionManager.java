package se.ifmo.server.collection;

import lombok.Getter;
import se.ifmo.common.model.MusicBand;
import se.ifmo.server.collection.id.IDGenerator;
import se.ifmo.server.config.Config;
import se.ifmo.server.io.file.CollectionHandler;
import se.ifmo.server.io.file.csv.CSVHandler;

import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Singleton class used for managing current collection.
 * <p>
 * Stores current collection in memory.
 * Must provide {@link Config} firstly by calling {@link CollectionManager#setConfig(Config)}.
 * </p>
 */
public class CollectionManager {
    private static CollectionManager instance;
    private static Config config;

    @Getter
    private final LocalDateTime initTime = LocalDateTime.now();
    private ArrayList<MusicBand> collection = new ArrayList<>();

    private CollectionManager() {
    }

    public static void setConfig(Config config) {
        CollectionManager.config = config;
    }

    /**
     * Method that returns instance of a class.
     * <p>
     * If instance is null it will create it. Otherwise, it'll return existing instance.
     * </p>
     *
     * @return {@code CollectionManager} representing current instance.
     * @throws IllegalStateException if config is not set.
     */
    public static CollectionManager getInstance() throws IllegalStateException {
        if (config == null) {
            throw new IllegalStateException("CollectionManager not initialized: provide Config first");
        }
        return instance == null ? instance = new CollectionManager() : instance;
    }

    public ArrayList<MusicBand> getCollection() {
        return new ArrayList<>(collection);
    }

    /**
     * Loads collection from file. File path is stored in provided {@link Config}.
     */
    public void load() {
        try (CollectionHandler<MusicBand> handler = new CSVHandler(config.getCollectionPath(), true)) {
            this.collection = handler.read();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * Saves collection to the file. File path if stored in provided {@link Config}.
     */
    public void save() {
        try (CollectionHandler<MusicBand> handler = new CSVHandler(config.getCollectionPath(), false)) {
            handler.write(collection);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * Removes all elements from collection.
     */
    public void clear() {
        collection.clear();
    }

    /**
     * Adds new element to the collection.
     */
    public void add(MusicBand band) {
        band.setId(IDGenerator.getInstance().generateID());
        collection.add(band);
    }

    /**
     * Removes element from collection by id.
     *
     * @return was the removal successful
     */
    public boolean remove(long id) {
        return collection.removeIf(band -> band.getId() == id);
    }

    /**
     * Updates element by its id.
     * <p>
     * Tries to remove element by specified id, and if deletion was successful, adds new element with provided id.
     * </p>
     *
     * @return was the update successful
     */
    public boolean update(long id, MusicBand band) {
        band.setId(id);
        if (!remove(id)) {
            return false;
        }
        collection.add(band);
        return true;
    }
}
