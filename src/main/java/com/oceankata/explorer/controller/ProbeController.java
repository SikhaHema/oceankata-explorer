package com.oceankata.explorer.controller;

import com.oceankata.explorer.dto.*;
import com.oceankata.explorer.model.*;
import com.oceankata.explorer.probe.ProbeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/probe")
public class ProbeController {

    private final ProbeService service;

    public ProbeController(ProbeService service) {
        this.service = service;
    }

    @PostMapping("/init")
    public String init(@RequestBody InitRequest req) {
        service.init(req.getX(), req.getY(), Direction.valueOf(req.getDirection()));
        return "Probe initialized";
    }

    @PostMapping("/commands")
    public ProbeResponse execute(@RequestBody CommandRequest req) {
        Probe probe = service.execute(req.getCommands());
        return new ProbeResponse(
                probe.getPosition().getX(),
                probe.getPosition().getY(),
                probe.getDirection(),
                probe.getVisited()
        );
    }

    @GetMapping("/status")
    public ProbeResponse status() {
        Probe probe = service.getProbe();
        return new ProbeResponse(
                probe.getPosition().getX(),
                probe.getPosition().getY(),
                probe.getDirection(),
                probe.getVisited()
        );
    }
}
