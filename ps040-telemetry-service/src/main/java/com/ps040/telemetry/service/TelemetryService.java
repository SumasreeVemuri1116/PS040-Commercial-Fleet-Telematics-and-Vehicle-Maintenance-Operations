package com.ps040.telemetry.service;

import com.ps040.telemetry.dto.TelemetryRequest;
import com.ps040.telemetry.entity.Telemetry;
import com.ps040.telemetry.repository.TelemetryRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

@Service
public class TelemetryService {

    private final TelemetryRepository repo;

    public TelemetryService(TelemetryRepository repo) {
        this.repo = repo;
    }

    public Telemetry save(TelemetryRequest request) {

        Telemetry telemetry = new Telemetry();

        telemetry.setVehicleId(request.vehicleId());
        telemetry.setTimestamp(LocalDateTime.now());
        telemetry.setSpeed(request.speed());
        telemetry.setFuelLevel(request.fuelLevel());
        telemetry.setEngineTemperature(
                request.engineTemperature()
        );
        telemetry.setOdometer(request.odometer());
        telemetry.setLatitude(request.latitude());
        telemetry.setLongitude(request.longitude());

        return repo.save(telemetry);
    }

    public List<Telemetry> vehicle(Long vehicleId) {

        return repo.findByVehicleIdOrderByTimestampDesc(
                vehicleId
        );
    }

    public Telemetry latest(Long vehicleId) {

        return repo.findFirstByVehicleIdOrderByTimestampDesc(
                vehicleId
        ).orElseThrow(() ->
                new NoSuchElementException(
                        "Telemetry not found"
                )
        );
    }
}