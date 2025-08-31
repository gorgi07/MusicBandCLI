package se.ifmo.common.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@JsonPropertyOrder({"x", "y"})
public class Coordinates implements Comparable<Coordinates>, Serializable {
    @Serial
    private static final long serialVersionUID = -4590549584558462524L;
    private static final float MAX_X = 859;

    private float x;
    private Double y;

    public Coordinates() {
    }

    /**
     * Constructs new {@code Coordinates} instance.
     *
     * @param x the x coordinate, a {@code float} value that must not exceed 859.
     * @param y the y coordinate, a non-null {@code Double} value.
     * @throws IllegalArgumentException if field constraints were violated.
     */
    public Coordinates(float x, Double y) throws IllegalArgumentException {
        if (x > MAX_X) throw new IllegalArgumentException("X is greater than 859");
        if (y == null) throw new IllegalArgumentException("Y cannot be null");
        this.x = x;
        this.y = y;
    }


    @Override
    public int compareTo(Coordinates other) {
        return Double.compare(this.x + this.y, other.x + other.y);
    }
}