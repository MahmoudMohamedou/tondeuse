package org.tondeuse.service;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.tondeuse.enums.Orientation;
import org.tondeuse.models.Grille;
import org.tondeuse.models.Point;
import org.tondeuse.models.Tondeuse;
import org.tondeuse.repository.TondeuseRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TondeuseServiceTest {
    @Mock
    private TondeuseRepository tondeuseRepository;
    @InjectMocks
    private TondeuseService tondeuseService;

    @ParameterizedTest(name = "tondeuse {index}, initialPosition: {1}, finalPosition={2}")
    @MethodSource("tondeuseArguments")
    @DisplayName("Doit retourner la bonne position du tondeuse pour chaque scénario")
    void calculer_la_position_finale_du_tondeuse_apres_instruction(Tondeuse tondeuse, String instruction, String positionFinale) {
        when(this.tondeuseRepository.findById(tondeuse.getId())).thenReturn(Optional.of(tondeuse));
        assertEquals(positionFinale, tondeuseService.calculerLaPositionFinaleDuTondeuse(tondeuse.getId(), instruction).result());

        verify(tondeuseRepository).findById(tondeuse.getId());
    }

    @Test
    @DisplayName("Doit retourner une erreur si la tondeuse n'existe pas")
    void calculer_la_position_finale_du_tondeuse_apres_instruction() {
        int tondeuseId = 1;
        String instruction = "GAGAGAGAA";
        when(this.tondeuseRepository.findById(tondeuseId)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> {
            tondeuseService.calculerLaPositionFinaleDuTondeuse(tondeuseId, instruction);
        });
        verify(tondeuseRepository).findById(tondeuseId);
    }


    @Test
    void enregistrer_une_tondeuse() {
        Tondeuse mockTondeuse = new Tondeuse(1, new Point(1, 1), Orientation.OUEST, new Grille(5, 5));
        when(tondeuseRepository.save(mockTondeuse)).thenReturn(any(Tondeuse.class));
        this.tondeuseService.save(mockTondeuse);
        verify(tondeuseRepository).save(mockTondeuse);
    }

    @Test
    void trouver_une_tondeuse() {
        Tondeuse mockTondeuse = new Tondeuse(1, new Point(1, 1), Orientation.OUEST, new Grille(5, 5));
        when(tondeuseRepository.findById(1)).thenReturn(Optional.of(mockTondeuse));
        this.tondeuseService.findById(1);
        verify(tondeuseRepository).findById(1);

    }

    @Test
    void recuperation_de_tous_les_tondeuses() {
        Tondeuse mockTondeuse = new Tondeuse(1, new Point(1, 1), Orientation.OUEST, new Grille(5, 5));
        when(tondeuseRepository.findAll()).thenReturn(List.of(mockTondeuse));
        this.tondeuseService.findAll();
        verify(tondeuseRepository).findAll();

    }

    @Test
    void generer_une_exception_si_tondeuse_existe_pas() {
        when(tondeuseRepository.findById(1)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> this.tondeuseService.findById(1));

        verify(tondeuseRepository).findById(1);
    }

    static Stream<Arguments> tondeuseArguments() {
        return Stream.of(
                Arguments.of(new Tondeuse(1, new Point(1, 2), Orientation.NORD, new Grille(5, 5)), "GAGAGAGAA", "1 3 N"),
                Arguments.of(new Tondeuse(2, new Point(3, 3), Orientation.EST, new Grille(5, 5)), "AADAADADDA", "5 1 E"),
                Arguments.of(new Tondeuse(3, new Point(5, 5), Orientation.NORD, new Grille(10, 10)), "DADADADAA", "5 6 N")
        );
    }
}