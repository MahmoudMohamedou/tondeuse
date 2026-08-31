package org.tondeuse.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.tondeuse.dto.TondeuseOutput;
import org.tondeuse.dto.TondeusePositionOutput;
import org.tondeuse.models.Tondeuse;
import org.tondeuse.service.TondeuseService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tondeuse")
public class TondeuseController {
    private final TondeuseService tondeuseService;

    public TondeuseController(TondeuseService tondeuseService) {
        this.tondeuseService = tondeuseService;
    }

    @GetMapping("{id}")
    public TondeuseOutput findById(@PathVariable Integer id) {

        Tondeuse tondeuse = this.tondeuseService.findById(id).orElse(null);

        return new TondeuseOutput(tondeuse.getId(), tondeuse.getPoint(), tondeuse.getOrientation(), tondeuse.getGrille());
    }

    @GetMapping("/final-position/{id}")
    public TondeusePositionOutput getFinalPosition(@PathVariable Integer id, @RequestParam @Pattern(
            regexp = "[ADG]+",
            message = "The instruction must be a sequence of A, D or G"
    ) String instruction) {
        return this.tondeuseService.calculerLaPositionFinaleDuTondeuse(id, instruction);
    }

    @GetMapping()
    public List<TondeuseOutput> findAll() {
        List<Tondeuse> tondeuses = this.tondeuseService.findAll();
        return tondeuses.stream().map(tondeuse -> new TondeuseOutput(tondeuse.getId(), tondeuse.getPoint(), tondeuse.getOrientation(), tondeuse.getGrille())).collect(Collectors.toList());
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public TondeuseOutput save(@RequestBody @Valid Tondeuse tondeuse) {
        Tondeuse tondeuseCree = this.tondeuseService.save(tondeuse);
        return new TondeuseOutput(tondeuseCree.getId(), tondeuse.getPoint(), tondeuse.getOrientation(), tondeuse.getGrille());
    }
}
