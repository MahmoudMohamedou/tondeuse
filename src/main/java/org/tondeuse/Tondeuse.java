package org.tondeuse;

import java.util.Map;

public class Tondeuse {
    private final Point point;
    private final OrientationEnum orientation;
    private final Grille grille;

    public Tondeuse(Point point, OrientationEnum orientation, Grille grille) {
        this.point = point;
        this.orientation = orientation;
        this.grille = grille;
    }

    private char calculerLaProchaineOrientation(char orientation, char direction) {
        Map<Character, Map<Character, Character>> orientations = Map.of(
                'N', Map.of('D', 'E', 'G', 'W'),
                'S', Map.of('D', 'W', 'G', 'E'),
                'W', Map.of('D', 'N', 'G', 'S'),
                'E', Map.of('D', 'S', 'G', 'N')
        );


        return orientations.get(orientation).get(direction);

    }

    private char calculerLaDimension(char orientation, char direction) {
        Map<Character, Map<Character, Character>> axes = Map.of(
                'N', Map.of('D', 'X', 'G', 'X', 'N', 'Y'),
                'S', Map.of('D', 'X', 'G', 'X', 'S', 'Y'),
                'W', Map.of('D', 'Y', 'G', 'Y', 'W', 'X'),
                'E', Map.of('D', 'Y', 'G', 'Y', 'E', 'X')
        );


        return axes.get(orientation).get(direction);

    }

    private int calculerLaValeurAJouter(char orientation, char direction) {
        Map<Character, Map<Character, Integer>> positions = Map.of(
                'N', Map.of('D', 1, 'G', -1, 'N', 1),
                'S', Map.of('D', -1, 'G', 1, 'S', -1),
                'W', Map.of('D', 1, 'G', -1, 'W', -1),
                'E', Map.of('D', -1, 'G', 1, 'E', 1)
        );


        return positions.get(orientation).get(direction);
    }


    public String calculerLaPositionFinaleDuTondeuseApresInstruction(String instruction) {

        char orientation = this.orientation.getValue();
        char direction = orientation;
        char precedenteOrientation = orientation;

        int nouveauX = this.point.x(), nouveauY = this.point.y();
        for (char character : instruction.toCharArray()) {

            if (character != 'A') {
                direction = character;
                precedenteOrientation = orientation;
                orientation = this.calculerLaProchaineOrientation(precedenteOrientation, direction);
                continue;

            }

            int threshold = this.calculerLaValeurAJouter(precedenteOrientation, direction);
            char axe = this.calculerLaDimension(precedenteOrientation, direction);
            int positionX = nouveauX + threshold;
            int positionY = nouveauY + threshold;
            if (axe == DirectionEnum.AXE_X.getValue() && positionX >= 0 && positionX <= grille.longueur()) {
                nouveauX = positionX;
            }

            if (axe == DirectionEnum.AXE_Y.getValue() && positionY >= 0 && positionY <= grille.largeur()) {
                nouveauY = positionY;
            }
        }
        return String.format("%d %d %c", nouveauX, nouveauY, orientation);
    }
}
