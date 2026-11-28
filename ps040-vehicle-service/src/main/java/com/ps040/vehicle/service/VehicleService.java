package com.ps040.vehicle.service;

import com.ps040.vehicle.dto.VehicleRequest;

import com.ps040.vehicle.entity.Vehicle;
import com.ps040.vehicle.entity.VehicleStatus;
import com.ps040.vehicle.repository.VehicleRepository;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

@Service
public class VehicleService {

    private final VehicleRepository repo;

    public VehicleService(VehicleRepository repo) {
        this.repo = repo;
    }

    public List<Vehicle> all() {
        return repo.findAll();
    }

    public Vehicle one(Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Vehicle not found"));
    }

    public Vehicle save(VehicleRequest request, Long id) {

        Vehicle vehicle;

        if (id == null) {
            vehicle = new Vehicle();
        } else {
            vehicle = one(id);
        }

        vehicle.setRegistrationNumber(request.registrationNumber());
        vehicle.setVehicleType(request.vehicleType());
        vehicle.setManufacturer(request.manufacturer());
        vehicle.setModel(request.model());
        vehicle.setManufacturingYear(request.manufacturingYear());
        vehicle.setFuelType(request.fuelType());
        vehicle.setCurrentMileage(request.currentMileage());
        vehicle.setStatus(request.status());
        vehicle.setDriverName(request.driverName());

        return repo.save(vehicle);
    }

    public void delete(Long id) {
        repo.delete(one(id));
    }

    public List<Vehicle> status(VehicleStatus status) {
        return repo.findByStatus(status);
    }
}