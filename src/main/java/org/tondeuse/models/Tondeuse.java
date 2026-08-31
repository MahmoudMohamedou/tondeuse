package org.tondeuse.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.tondeuse.enums.Orientation;

@Entity
public class Tondeuse {

    @Id @GeneratedValue
    private int id;
    @ManyToOne(cascade = CascadeType.PERSIST)
    @NotNull
    private Point point;
    private Orientation orientation;
    @ManyToOne(cascade = CascadeType.PERSIST)
    private Grille grille;

    @JsonCreator
    public Tondeuse() {}
    public Tondeuse(int id, Point point, Orientation orientation, Grille grille) {
        this.id = id;
        this.point = point;
        this.orientation = orientation;
        this.grille = grille;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Point getPoint() {
        return point;
    }

    public void setPoint(Point point) {
        this.point = point;
    }

    public Orientation getOrientation() {
        return orientation;
    }

    public void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }

    public Grille getGrille() {
        return grille;
    }

    public void setGrille(Grille grille) {
        this.grille = grille;
    }
}
