package org.tondeuse.controller;

import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.tondeuse.dto.TondeuseDTO;
import org.tondeuse.enums.Orientation;
import org.tondeuse.models.Grille;
import org.tondeuse.models.Point;
import org.tondeuse.models.Tondeuse;
import org.tondeuse.service.TondeuseService;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TondeuseController.class)
@AutoConfigureMockMvc
class TondeuseControllerTest {

    @MockitoBean
    private TondeuseService tondeuseService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void findById() throws Exception {
        // given
        Tondeuse tondeuse = new Tondeuse(1, new Point(1, 1), Orientation.OUEST, new Grille(5, 5));

        when(tondeuseService.findById(1)).thenReturn(Optional.of(tondeuse));

        mockMvc.perform(get("/tondeuse/1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON.toString()))
                .andExpect(content().json("""
                        { "data": %s }     
                        """.formatted(new ObjectMapper().writeValueAsString(tondeuse))));

        verify(tondeuseService).findById(1);
    }

    @Test
    void getFinalPosition() throws Exception {
        // given
        Tondeuse tondeuse = new Tondeuse(1, new Point(1, 2), Orientation.NORD, new Grille(5, 5));


        when(tondeuseService.calculerLaPositionFinaleDuTondeuse(tondeuse.getId(), "GAGAGAGAA")).thenReturn(new TondeuseDTO("1 3 N"));

        mockMvc.perform(get("/final-position/1").param("instruction", "GAGAGAGAA"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON.toString()))
                .andExpect(jsonPath("$.data.result").value("1 3 N"));

        verify(tondeuseService).calculerLaPositionFinaleDuTondeuse(1, "GAGAGAGAA");

    }

    @Test
    void findAll() throws Exception {
        // given
        Tondeuse tondeuse = new Tondeuse(1, new Point(1, 1), Orientation.OUEST, new Grille(5, 5));

        when(tondeuseService.findAll()).thenReturn(List.of(tondeuse));

        mockMvc.perform(get("/tondeuse"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON.toString()))
                .andExpect(content().json("""
                        { "data": %s }     
                        """.formatted(new ObjectMapper().writeValueAsString(List.of(tondeuse)))));

        verify(tondeuseService).findAll();
    }

    @Test
    void save() throws Exception {
        Tondeuse tondeuse = new Tondeuse(1, new Point(1, 1), Orientation.OUEST, new Grille(5, 5));

        when(tondeuseService.save(any(Tondeuse.class))).thenReturn(tondeuse);

        mockMvc.perform(post("/tondeuse").contentType("application/json").content(new ObjectMapper().writeValueAsString(tondeuse)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON.toString()))
                .andExpect(content().json("""
                        { "data": %s }     
                        """.formatted(new ObjectMapper().writeValueAsString(tondeuse))));

        verify(tondeuseService).save(any(Tondeuse.class));
    }
}