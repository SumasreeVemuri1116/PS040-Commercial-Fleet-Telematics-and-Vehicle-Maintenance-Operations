package com.ps040.telemetry.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record TelemetryRequest(

        @NotNull(message = "Vehicle ID is required")
        Long vehicleId,

        @PositiveOrZero(message = "Speed cannot be negative")
        Double speed,

        @PositiveOrZero(message = "Fuel level cannot be negative")
        Double fuelLevel,

        @PositiveOrZero(message = "Engine temperature cannot be negative")
        Double engineTemperature,

        @PositiveOrZero(message = "Odometer cannot be negative")
        Double odometer,

        @NotNull(message = "Latitude is required")
        Double latitude,

        @NotNull(message = "Longitude is required")
        Double longitude

) {
}