package org.tondeuse.service;

import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.tondeuse.dto.TondeusePositionOutput;
import org.tondeuse.enums.Orientation;
import org.tondeuse.models.Tondeuse;
import org.tondeuse.repository.TondeuseRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TondeuseService {
    private final Logger logger = LoggerFactory.getLogger(TondeuseService.class);
    private final TondeuseRepository tondeuseRepository;

    public TondeuseService(TondeuseRepository tondeuseRepository) {
        this.tondeuseRepository = tondeuseRepository;
    }

    public Tondeuse save(Tondeuse tondeuse) {
        return this.tondeuseRepository.save(tondeuse);
    }

    public Optional<Tondeuse> findById(Integer id) {
        Optional <Tondeuse> tondeuse = this.tondeuseRepository.findById(id);
        if (tondeuse.isEmpty()) {
            throw new EntityNotFoundException("Tondeuse not found with id: " + id);
        }
        return tondeuse;
    }

    public List<Tondeuse> findAll() {
        return this.tondeuseRepository.findAll();
    }

    /**
     * Method qui permet de calculer la position finale du tondeuse
     * après une serie d'instruction
     *
     * @param instruction Une chaine d'instruction (A: Avancer, G: Tourner à gauche, D: Tourner à droite)
     * @return Retourne la position et l'orientation finale
     */
    public TondeusePositionOutput calculerLaPositionFinaleDuTondeuse(int id, String instruction) {
        Optional<Tondeuse> tondeuse = this.tondeuseRepository.findById(id);

        if (tondeuse.isEmpty()) {
            logger.error("No Tondeuse found with id " + id);
            throw new EntityNotFoundException("No Tondeuse found with id " + id);
        }
        int finalPositionX = tondeuse.get().getPoint().getX();
        int finalPositionY = tondeuse.get().getPoint().getY();
        Orientation orientation = tondeuse.get().getOrientation();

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

            if (nouveauX >= 0 && nouveauX <= tondeuse.get().getGrille().getLongueur()) {
                finalPositionX = nouveauX;
            }

            if (nouveauY >= 0 && nouveauY <= tondeuse.get().getGrille().getLargeur()) {
                finalPositionY = nouveauY;
            }
        }

        String result = String.format("%d %d %c", finalPositionX, finalPositionY, orientation.getValue());

        return new TondeusePositionOutput(result);
    }
}
