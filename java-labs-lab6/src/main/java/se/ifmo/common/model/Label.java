package se.ifmo.common.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@JsonPropertyOrder({"bands"})
public class Label implements Comparable<Label>, Serializable {
    @Serial
    private static final long serialVersionUID = 7210802288565031819L;

    private Integer bands;

    public Label() {
    }

    public Label(Integer bands) {
        this.bands = bands;
    }

    @Override
    public int compareTo(Label other) {
        return Integer.compare(this.bands, other.bands);
    }
}
