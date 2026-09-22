package com.ps040.maintenance.repository;

import com.ps040.maintenance.entity.MaintenanceRecord;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceRepository
        extends JpaRepository<MaintenanceRecord, Long> {

    List<MaintenanceRecord> findByVehicleId(Long vehicleId);
}