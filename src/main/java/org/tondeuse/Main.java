package org.tondeuse;

public class Main {
    public static void main(String[] args) {
        Point point = new Point(5, 5);
        Grille grille = new Grille(10, 10);
        Tondeuse tondeuse = new Tondeuse(point, OrientationEnum.NORD, grille);
        System.out.printf("Final Position: %s\n", tondeuse.calculerLaPositionFinaleDuTondeuseApresInstruction("DADADADAA"));
    }
}