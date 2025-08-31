package se.ifmo.common.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * Represents main collection element.
 * It doesn't have public constructor, so in order to create instance of a {@code MusicBand} {@link MusicBandBuilder}
 * must be used.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@JsonPropertyOrder({"id", "creationDate", "name", "coordinates", "numberOfParticipants", "singlesCount", "description", "genre", "label"})
public class MusicBand implements Comparable<MusicBand>, Serializable {
    @Serial
    private static final long serialVersionUID = -8308774063105741231L;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private final java.time.LocalDateTime creationDate = java.time.LocalDateTime.now();
    @Setter
    private Long id = -1L;
    private String name;
    @JsonUnwrapped
    private Coordinates coordinates;
    private int numberOfParticipants;
    private Long singlesCount;
    private String description;
    private MusicGenre genre;
    @JsonUnwrapped
    private Label label;

    private MusicBand() {
        super();
    }

    private MusicBand(MusicBandBuilder builder) {
        name = builder.band.getName();
        coordinates = builder.band.getCoordinates();
        numberOfParticipants = builder.band.getNumberOfParticipants();
        singlesCount = builder.band.getSinglesCount();
        description = builder.band.getDescription();
        genre = builder.band.getGenre();
        label = builder.band.getLabel();
    }

    /**
     * Compare done by field {@code numberOfParticipants}
     */
    @Override
    public int compareTo(MusicBand other) {
        return Integer.compare(numberOfParticipants, other.numberOfParticipants);
    }

    /**
     * {@code static} class which represents collection builder.
     * <p>
     * Using set methods must be filled all desired fields according to their constraints. In order to create
     * new instance of {@code MusicBand} {@link MusicBandBuilder#build()} need to be called.
     * </p>
     */
    public static class MusicBandBuilder {
        private final MusicBand band = new MusicBand();

        public MusicBandBuilder setName(String name) throws IllegalArgumentException {
            if (name == null || name.trim().isEmpty())
                throw new IllegalArgumentException("Name cannot be null or empty");
            band.name = name;
            return this;
        }

        public MusicBandBuilder setCoordinates(Coordinates coordinates) throws IllegalArgumentException {
            if (coordinates == null)
                throw new IllegalArgumentException("Coordinates cannot be null");
            band.coordinates = coordinates;
            return this;
        }

        public MusicBandBuilder setNumberOfParticipants(int numberOfParticipants) throws IllegalArgumentException {
            if (numberOfParticipants < 0)
                throw new IllegalArgumentException("Number of participants cannot be negative");
            band.numberOfParticipants = numberOfParticipants;
            return this;
        }

        public MusicBandBuilder setSinglesCount(Long singlesCount) {
            if (singlesCount != null && singlesCount < 0)
                throw new IllegalArgumentException("Singles count cannot be negative");
            band.singlesCount = singlesCount;
            return this;
        }

        public MusicBandBuilder setDescription(String description) {
            band.description = description;
            return this;
        }

        public MusicBandBuilder setGenre(MusicGenre genre) {
            band.genre = genre;
            return this;
        }

        public MusicBandBuilder setLabel(Label label) throws IllegalArgumentException {
            if (label == null)
                throw new IllegalArgumentException("Label cannot be null");
            band.label = label;
            return this;
        }

        /**
         * Creates new instance of {@code MusicBand} filling it with values that were set before.
         *
         * @return new instance of {@code MusicBand}.
         */
        public MusicBand build() {
            return new MusicBand(this);
        }
    }
}
