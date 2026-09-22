package com.ps040.telemetry.repository;

import com.ps040.telemetry.entity.Telemetry;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TelemetryRepository
        extends JpaRepository<Telemetry, Long> {

    List<Telemetry> findByVehicleIdOrderByTimestampDesc(
            Long vehicleId
    );

    Optional<Telemetry> findFirstByVehicleIdOrderByTimestampDesc(
            Long vehicleId
    );
}