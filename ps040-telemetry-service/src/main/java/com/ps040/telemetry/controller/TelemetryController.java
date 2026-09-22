package com.ps040.telemetry.controller;

import com.ps040.telemetry.dto.TelemetryRequest;
import com.ps040.telemetry.entity.Telemetry;
import com.ps040.telemetry.service.TelemetryService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/telemetry")
public class TelemetryController {

    private final TelemetryService service;

    public TelemetryController(TelemetryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Telemetry> create(
            @Valid @RequestBody TelemetryRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.save(request));
    }

    @GetMapping("/vehicle/{vehicleId}")
    public List<Telemetry> vehicle(
            @PathVariable Long vehicleId) {

        return service.vehicle(vehicleId);
    }

    @GetMapping("/latest/{vehicleId}")
    public Telemetry latest(
            @PathVariable Long vehicleId) {

        return service.latest(vehicleId);
    }
}