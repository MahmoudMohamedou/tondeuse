package org.tondeuse;

import org.tondeuse.enums.Orientation;
import org.tondeuse.records.Grille;
import org.tondeuse.records.Point;

public class Main {
    public static void main(String[] args) {
        Point point = new Point(1, 2);
        Grille grille = new Grille(10, 10);
        Tondeuse tondeuse = new Tondeuse(point, Orientation.NORD, grille);
        //System.out.printf("Final Position: %s\n", tondeuse.calculerLaPositionFinaleDuTondeuseApresInstruction("DADADADAA"));
        System.out.printf("Final Position: %s\n", tondeuse.calculerLaPositionFinaleDuTondeuse("GAGAGAGAA"));

    }
}