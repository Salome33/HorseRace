package com.example.horserace.web;

import com.example.horserace.service.RaceService;
import com.example.horserace.web.dto.StateDto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RaceController {

    private final RaceService service;

    public RaceController(RaceService service) {
        this.service = service;
    }

    @GetMapping("/state")
    public StateDto state() {
        return StateDto.from(service.getState());
    }

    @PostMapping("/new")
    public StateDto newRace(@RequestBody NewRaceRequest req) {
        return StateDto.from(service.newRace(req.players));
    }

    @PostMapping("/step")
    public StateDto step() {
        return StateDto.from(service.step());
    }

    @PostMapping("/run")
    public StateDto run() {
        return StateDto.from(service.runToEnd());
    }
}