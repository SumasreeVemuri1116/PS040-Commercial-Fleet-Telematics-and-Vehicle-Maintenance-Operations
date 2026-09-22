package com.ps040.maintenance.dto;

import com.ps040.maintenance.entity.MaintenanceStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public record MaintenanceRequest(

        @NotNull(message = "Vehicle ID is required")
        Long vehicleId,

        @NotBlank(message = "Service type is required")
        String serviceType,

        String description,

        @NotNull(message = "Service date is required")
        LocalDate serviceDate,

        LocalDate nextServiceDate,

        @NotNull(message = "Mileage at service is required")
        @PositiveOrZero(message = "Mileage cannot be negative")
        Double mileageAtService,

        @NotNull(message = "Cost is required")
        @PositiveOrZero(message = "Cost cannot be negative")
        Double cost,

        @NotBlank(message = "Technician name is required")
        String technicianName,

        @NotNull(message = "Maintenance status is required")
        MaintenanceStatus status

) {
}