package com.ps040.vehicle.controller;

import com.ps040.vehicle.dto.VehicleRequest;
import com.ps040.vehicle.entity.Vehicle;
import com.ps040.vehicle.entity.VehicleStatus;
import com.ps040.vehicle.service.VehicleService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @GetMapping
    public List<Vehicle> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Vehicle one(@PathVariable Long id) {
        return service.one(id);
    }

    @GetMapping("/status/{status}")
    public List<Vehicle> status(@PathVariable VehicleStatus status) {
        return service.status(status);
    }

    @PostMapping
    public ResponseEntity<Vehicle> create(
            @Valid @RequestBody VehicleRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.save(request, null));
    }

    @PutMapping("/{id}")
    public Vehicle update(
            @PathVariable Long id,
            @Valid @RequestBody VehicleRequest request) {

        return service.save(request, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }
}