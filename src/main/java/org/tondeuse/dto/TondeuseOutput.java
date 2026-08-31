package org.tondeuse.dto;

import org.tondeuse.enums.Orientation;
import org.tondeuse.models.Grille;
import org.tondeuse.models.Point;

public record TondeuseOutput(
        int id,
        Point point,
        Orientation orientation,
        Grille grille
) {
}
