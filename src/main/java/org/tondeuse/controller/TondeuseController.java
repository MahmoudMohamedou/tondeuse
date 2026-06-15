package org.tondeuse.controller;
import jakarta.validation.constraints.Pattern;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.tondeuse.service.TondeuseService;
import org.tondeuse.dto.TondeuseDTO;
import org.tondeuse.models.Tondeuse;

import java.util.List;
import java.util.Optional;

@RestController
@Validated
public class TondeuseController {
    private final TondeuseService tondeuseService;

    public TondeuseController(TondeuseService tondeuseService) {
        this.tondeuseService = tondeuseService;
    }

    @GetMapping("/tondeuse/{id}")
    public Optional<Tondeuse> findById(@PathVariable Integer id) {
        return this.tondeuseService.findById(id);
    }

    @GetMapping("/final-position/{id}")
    public TondeuseDTO getFinalPosition(@PathVariable Integer id, @RequestParam @Pattern(
            regexp = "[ADG]+",
            message = "The instruction must be a sequence of A, D or G"
    ) String instruction) {
        return this.tondeuseService.calculerLaPositionFinaleDuTondeuse(id, instruction);
    }

    @GetMapping("/tondeuse")
    public List<Tondeuse> findById() {
        return this.tondeuseService.findAll();
    }

    @PostMapping("/tondeuse")
    public Tondeuse save(@RequestBody Tondeuse tondeuse) {
        return this.tondeuseService.save(tondeuse);
    }
}
