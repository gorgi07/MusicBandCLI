package se.ifmo.client.io.util;

import se.ifmo.common.io.interfaces.StringHandler;
import se.ifmo.common.model.Coordinates;
import se.ifmo.common.model.Label;
import se.ifmo.common.model.MusicBand;
import se.ifmo.common.model.MusicGenre;

import java.io.IOException;
import java.util.Arrays;

/**
 * Utility reader for retrieving next {@link MusicBand} element from specified endpoint.
 */
public class BandReader {
    private final StringHandler handler;

    /**
     * Constructs reader instance with specified handler.
     *
     * @param ioHandler handler from which elements will be extracted.
     */
    public BandReader(StringHandler ioHandler) {
        this.handler = ioHandler;
    }

    /**
     * Read next {@link MusicBand}
     * <p>
     * Subsequently asks for 7 fields of {@link MusicBand} considering field constraints:
     * <ul>
     *     <li>Name</li>
     *     <li>Coordinates</li>
     *     <li>Number of participants</li>
     *     <li>Singles count</li>
     *     <li>Description</li>
     *     <li>Genre</li>
     *     <li>Label</li>
     * </ul>
     * </p>
     *
     * @throws IOException if an I/O error occurred.
     */
    public MusicBand read() throws IOException {
        MusicBand.MusicBandBuilder builder = new MusicBand.MusicBandBuilder();
        readBand(builder, handler);
        return builder.build();
    }

    private void readBand(MusicBand.MusicBandBuilder builder, StringHandler handler) throws IOException {
        FieldReader fr = new FieldReader(handler, builder);
        fr.readField("Name: ", this::parseName);
        fr.readField("Coordinates: ", this::parseCoordinates);
        fr.readField("Number of participants: ", this::parseNumberOfParticipants);
        fr.readField("Singles count: ", this::parseSinglesCount);
        fr.readField("Description: ", this::parseDescription);
        fr.readField("Genre: %s ".formatted(Arrays.toString(MusicGenre.values())), this::parseGenre);
        fr.readField("Label (number): ", this::parseLabel);
    }

    private void parseName(MusicBand.MusicBandBuilder builder, String name) {
        builder.setName(name);
    }

    private void parseCoordinates(MusicBand.MusicBandBuilder builder, String coordinates) {
        if (coordinates == null) {
            throw new IllegalArgumentException("Coordinates cannot be null");
        }
        String[] split = coordinates.split("\\s+");
        if (split.length != 2) {
            throw new IllegalArgumentException("Must be exactly 2 fields.");
        }
        float x = Float.parseFloat(split[0]);
        Double y = Double.parseDouble(split[1]);
        builder.setCoordinates(new Coordinates(x, y));
    }

    private void parseNumberOfParticipants(MusicBand.MusicBandBuilder builder, String numberOfParticipants) {
        int num = Integer.parseInt(numberOfParticipants);
        builder.setNumberOfParticipants(num);
    }

    private void parseSinglesCount(MusicBand.MusicBandBuilder builder, String singlesCount) {
        long num = Long.parseLong(singlesCount);
        builder.setSinglesCount(num);
    }

    private void parseDescription(MusicBand.MusicBandBuilder builder, String description) {
        builder.setDescription(description);
    }

    private void parseGenre(MusicBand.MusicBandBuilder builder, String genre) {
        MusicGenre genreEnum = genre == null ? null : MusicGenre.valueOf(genre.toUpperCase());
        builder.setGenre(genreEnum);
    }

    private void parseLabel(MusicBand.MusicBandBuilder builder, String label) {
        int number = Integer.parseInt(label);
        builder.setLabel(new Label(number));
    }
}
