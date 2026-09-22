package com.ps040.maintenance.service;

import com.ps040.maintenance.dto.MaintenanceRequest;
import com.ps040.maintenance.entity.MaintenanceRecord;
import com.ps040.maintenance.repository.MaintenanceRepository;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

@Service
public class MaintenanceService {

    private final MaintenanceRepository repo;

    public MaintenanceService(MaintenanceRepository repo) {
        this.repo = repo;
    }

    public List<MaintenanceRecord> all() {
        return repo.findAll();
    }

    public MaintenanceRecord one(Long id) {

        return repo.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Maintenance record not found"
                        )
                );
    }

    public List<MaintenanceRecord> byVehicle(Long vehicleId) {
        return repo.findByVehicleId(vehicleId);
    }

    public MaintenanceRecord save(
            MaintenanceRequest request,
            Long id) {

        MaintenanceRecord maintenance;

        if (id == null) {
            maintenance = new MaintenanceRecord();
        } else {
            maintenance = one(id);
        }

        maintenance.setVehicleId(request.vehicleId());
        maintenance.setServiceType(request.serviceType());
        maintenance.setDescription(request.description());
        maintenance.setServiceDate(request.serviceDate());
        maintenance.setNextServiceDate(request.nextServiceDate());
        maintenance.setMileageAtService(
                request.mileageAtService()
        );
        maintenance.setCost(request.cost());
        maintenance.setTechnicianName(
                request.technicianName()
        );
        maintenance.setStatus(request.status());

        return repo.save(maintenance);
    }

    public void delete(Long id) {
        repo.delete(one(id));
    }
}