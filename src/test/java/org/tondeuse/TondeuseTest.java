package org.tondeuse;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.tondeuse.enums.Orientation;
import org.tondeuse.models.Grille;
import org.tondeuse.models.Point;
import org.tondeuse.models.Tondeuse;
import org.tondeuse.repository.TondeuseRepository;
import org.tondeuse.service.TondeuseService;

import java.util.Optional;

import static org.mockito.Mockito.when;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TondeuseTest {
    @MockitoBean
    private TondeuseRepository tondeuseRepository;
    private final TondeuseService tondeuseService;

    @Autowired
    public TondeuseTest(TondeuseService tondeuseService) {
        this.tondeuseService = tondeuseService;
    }

    @Test
    @DisplayName("Doit retourner la bonne position du tondeuse pour chaque scénario")
    void calculerLaPositionFinaleDuTondeuseApresInstruction() {

        // SCENARIO (5 5 1 2 N)

        Point point1 = new Point(1, 2);
        Grille grille1 = new Grille(5, 5);
        Tondeuse tondeuse1 = new Tondeuse(1, point1, Orientation.NORD, grille1);

        // SCENARIO (5 5 3 3 E)

        Point point2 = new Point(3, 3);
        Grille grille2 = new Grille(5, 5);
        Tondeuse tondeuse2 = new Tondeuse(2, point2, Orientation.EST, grille2);

        // SCENARIO (10 10 5 5 N)

        Point point3 = new Point(5, 5);
        Grille grille3 = new Grille(10, 10);
        Tondeuse tondeuse3 = new Tondeuse(3, point3, Orientation.NORD, grille3);

        when(this.tondeuseRepository.findById(1)).thenReturn(Optional.of(tondeuse1));
        when(this.tondeuseRepository.findById(2)).thenReturn(Optional.of(tondeuse2));
        when(this.tondeuseRepository.findById(3)).thenReturn(Optional.of(tondeuse3));


        assertAll(
                () -> assertEquals("1 3 N", tondeuseService.calculerLaPositionFinaleDuTondeuse(1, "GAGAGAGAA").result()),
                () -> assertEquals("5 1 E", tondeuseService.calculerLaPositionFinaleDuTondeuse(2, "AADAADADDA").result()),
                () -> assertEquals("5 6 N", tondeuseService.calculerLaPositionFinaleDuTondeuse(3, "DADADADAA").result())
        );
    }
}