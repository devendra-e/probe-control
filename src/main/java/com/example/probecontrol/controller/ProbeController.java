package com.example.probecontrol.controller;

import com.example.probecontrol.model.CommandRequest;
import com.example.probecontrol.model.Probe;
import com.example.probecontrol.service.ProbeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/probe")
public class ProbeController {

    private final ProbeService service;

    public ProbeController(ProbeService service) {
        this.service = service;
    }

    @PostMapping("/command")
    public ResponseEntity<Probe> sendCommands(@RequestBody CommandRequest request) {
        Probe result = service.execute(request);
        return ResponseEntity.ok(result);
    }
}
