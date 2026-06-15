package org.tondeuse;

import org.tondeuse.enums.Avancer;
import org.tondeuse.enums.Direction;
import org.tondeuse.enums.Orientation;
import org.tondeuse.enums.Rotation;
import org.tondeuse.records.Axe;
import org.tondeuse.records.Grille;
import org.tondeuse.records.Point;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Tondeuse {
    private final Point point;
    private final Orientation orientation;
    private final Grille grille;

    public Tondeuse(Point point, Orientation orientation, Grille grille) {
        this.point = point;
        this.orientation = orientation;
        this.grille = grille;
    }

    /**
     * Method qui permet de calculer la prochaine orientation
     * en fonction de l'orientation initiale et la direction
     *
     * @param orientation Orientation initial
     * @param direction   La direction (G: Gauche, D: Droite)
     * @return Retourne l'orientation finale
     */
    private Orientation calculerLaProchaineOrientation(Orientation orientation, Rotation direction) {
        Map<Orientation, Map<Rotation, Orientation>> orientations = Map.of(
                Orientation.NORD, Map.of(Rotation.A_DROITE, Orientation.EST, Rotation.A_GAUCHE, Orientation.OUEST),
                Orientation.SUD, Map.of(Rotation.A_DROITE, Orientation.OUEST, Rotation.A_GAUCHE, Orientation.EST),
                Orientation.OUEST, Map.of(Rotation.A_DROITE, Orientation.NORD, Rotation.A_GAUCHE, Orientation.SUD),
                Orientation.EST, Map.of(Rotation.A_DROITE, Orientation.SUD, Rotation.A_GAUCHE, Orientation.NORD)
        );


        return orientations.get(orientation).get(direction);

    }

    /**
     * Method qui permet de calculer en fonction de l'orientation
     * l'axe de déplacement et la valeur du déplacement
     *
     * @param orientation L'orientation initiale
     * @return Retourne la valeur du déplacement et l'axe
     */
    private Axe calculerLaMargeEtLaDimension(Avancer orientation) {
        Map<Avancer, Axe> axes = Map.of(
                Avancer.AVANCER_VERS_EST, new Axe(1, Direction.AXE_X),
                Avancer.AVANCER_VERS_OUEST, new Axe(-1, Direction.AXE_X),
                Avancer.AVANCER_VERS_NORD, new Axe(1, Direction.AXE_Y),
                Avancer.AVANCER_VERS_SUD, new Axe(-1, Direction.AXE_Y)
        );
        return axes.get(orientation);

    }

    // Calculer la position en utilisant le switch
    public String calculerLaPositionFinaleDuTondeuse(String instruction) {
        int finalPositionX = this.point.x();
        int finalPositionY = this.point.y();
        Orientation orientation = this.orientation;

        for (char character : instruction.toCharArray()) {
            int nouveauX = finalPositionX;
            int nouveauY = finalPositionY;
            String direction = Stream.of(orientation.getValue(), character).map(String::valueOf).collect(Collectors.joining());
            switch (direction) {
                case "NA":
                    nouveauY++;
                    break;
                case "NG":
                case "SD":
                    orientation = Orientation.OUEST;
                    break;
                case "ND":
                case "SG":
                    orientation = Orientation.EST;
                    break;
                case "SA":
                    nouveauY--;
                    break;
                case "WA":
                    nouveauX--;
                    break;
                case "WG":
                case "ED":
                    orientation = Orientation.SUD;
                    break;
                case "WD":
                case "EG":
                    orientation = Orientation.NORD;
                    break;
                case "EA":
                    nouveauX++;
                    break;


                default:
                    throw new RuntimeException("Direction is unknown");
            }

            if (nouveauX >= 0 && nouveauX <= grille.longueur()) {
                finalPositionX = nouveauX;
            }

            if (nouveauY >= 0 && nouveauY <= grille.largeur()) {
                finalPositionY = nouveauY;
            }
        }

        return String.format("%d %d %c", finalPositionX, finalPositionY, orientation.getValue());

    }


    /**
     * Method qui permet de calculer la position finale du tondeuse
     * après une serie d'instruction
     *
     * @param instruction Une chaine d'instruction (A: Avancer, G: Tourner à gauche, D: Tourner à droite)
     * @return Retourne la position et l'orientation finale
     */
    public String calculerLaPositionFinaleDuTondeuseApresInstruction(String instruction) {

        Orientation orientation = this.orientation;

        int nouveauX = this.point.x(), nouveauY = this.point.y();
        for (char character : instruction.toCharArray()) {
            char avance = 'A';

            if (character != avance) {
                Rotation rotation = Rotation.fromValue(character);
                orientation = this.calculerLaProchaineOrientation(orientation, rotation);
                continue;

            }

            String key = Stream.of(orientation.getValue(), character).map(String::valueOf).collect(Collectors.joining());
            Axe axe = this.calculerLaMargeEtLaDimension(Avancer.fromValue(key));
            int positionX = nouveauX + axe.marge();
            int positionY = nouveauY + axe.marge();
            if (axe.axe() == Direction.AXE_X && positionX >= 0 && positionX <= grille.longueur()) {
                nouveauX = positionX;
            }

            if (axe.axe() == Direction.AXE_Y && positionY >= 0 && positionY <= grille.largeur()) {
                nouveauY = positionY;
            }
        }
        return String.format("%d %d %c", nouveauX, nouveauY, orientation.getValue());
    }
}
