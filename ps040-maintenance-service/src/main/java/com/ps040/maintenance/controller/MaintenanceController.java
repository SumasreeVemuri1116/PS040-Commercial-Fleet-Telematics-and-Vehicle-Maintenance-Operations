package com.ps040.maintenance.controller;

import com.ps040.maintenance.dto.MaintenanceRequest;
import com.ps040.maintenance.entity.MaintenanceRecord;
import com.ps040.maintenance.service.MaintenanceService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService service;

    public MaintenanceController(MaintenanceService service) {
        this.service = service;
    }

    @GetMapping
    public List<MaintenanceRecord> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public MaintenanceRecord one(@PathVariable Long id) {
        return service.one(id);
    }

    @GetMapping("/vehicle/{vehicleId}")
    public List<MaintenanceRecord> byVehicle(
            @PathVariable Long vehicleId) {

        return service.byVehicle(vehicleId);
    }

    @PostMapping
    public ResponseEntity<MaintenanceRecord> create(
            @Valid @RequestBody MaintenanceRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.save(request, null));
    }

    @PutMapping("/{id}")
    public MaintenanceRecord update(
            @PathVariable Long id,
            @Valid @RequestBody MaintenanceRequest request) {

        return service.save(request, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }
}