package org.tondeuse;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tondeuse.enums.Orientation;
import org.tondeuse.records.Grille;
import org.tondeuse.records.Point;

import static org.junit.jupiter.api.Assertions.*;

class TondeuseTest {

    @Test
    @DisplayName("Doit retourner la bonne position du tondeuse pour chaque scénario")
    void calculerLaPositionFinaleDuTondeuseApresInstruction() {

        // SCENARIO (5 5 1 2 N)

        Point point1 = new Point(1, 2);
        Grille grille1 = new Grille(5, 5);
        Tondeuse tondeuse1 = new Tondeuse(point1, Orientation.NORD, grille1);

        // SCENARIO (5 5 3 3 E)

        Point point2 = new Point(3, 3);
        Grille grille2 = new Grille(5, 5);
        Tondeuse tondeuse2 = new Tondeuse(point2, Orientation.EST, grille2);

        // SCENARIO (10 10 5 5 N)

        Point point3 = new Point(5, 5);
        Grille grille3 = new Grille(10, 10);
        Tondeuse tondeuse3 = new Tondeuse(point3, Orientation.NORD, grille3);

//        assertAll(
//                () -> assertEquals("1 3 N", tondeuse1.calculerLaPositionFinaleDuTondeuse("GAGAGAGAA")),
//                () -> assertEquals("5 1 E", tondeuse2.calculerLaPositionFinaleDuTondeuse("AADAADADDA")),
//                () -> assertEquals("5 6 N", tondeuse3.calculerLaPositionFinaleDuTondeuse("DADADADAA"))
//        );


        assertAll(
                () -> assertEquals("1 3 N", tondeuse1.calculerLaPositionFinaleDuTondeuseApresInstruction("GAGAGAGAA")),
                () -> assertEquals("5 1 E", tondeuse2.calculerLaPositionFinaleDuTondeuseApresInstruction("AADAADADDA")),
                () -> assertEquals("5 6 N", tondeuse3.calculerLaPositionFinaleDuTondeuseApresInstruction("DADADADAA"))
        );
    }
}