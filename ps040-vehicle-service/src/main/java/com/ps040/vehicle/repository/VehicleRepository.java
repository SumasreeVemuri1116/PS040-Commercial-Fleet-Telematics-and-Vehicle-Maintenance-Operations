package com.ps040.vehicle.repository;
import com.ps040.vehicle.entity.*;import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;
public interface VehicleRepository extends JpaRepository<Vehicle,Long>{List<Vehicle> findByStatus(VehicleStatus status);}
