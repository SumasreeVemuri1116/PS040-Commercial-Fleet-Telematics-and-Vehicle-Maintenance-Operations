package com.ps040.vehicle.dto;

import com.ps040.vehicle.entity.VehicleStatus;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record VehicleRequest(

        @NotBlank(message = "Registration number is required")
        String registrationNumber,

        @NotBlank(message = "Vehicle type is required")
        String vehicleType,

        @NotBlank(message = "Manufacturer is required")
        String manufacturer,

        @NotBlank(message = "Model is required")
        String model,

        @NotNull(message = "Manufacturing year is required")
        @Min(value = 1900, message = "Manufacturing year must be 1900 or later")
        Integer manufacturingYear,

        @NotBlank(message = "Fuel type is required")
        String fuelType,

        @NotNull(message = "Current mileage is required")
        @PositiveOrZero(message = "Mileage cannot be negative")
        Double currentMileage,

        @NotNull(message = "Vehicle status is required")
        VehicleStatus status,

        String driverName

) {
}