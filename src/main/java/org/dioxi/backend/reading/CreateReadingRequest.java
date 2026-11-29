package org.dioxi.backend.reading;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.Instant;

public record CreateReadingRequest(
        Instant measuredAt,
        @NotNull @PositiveOrZero Integer co2Ppm,
        @NotNull Double temperatureC,
        @NotNull @DecimalMin("0") @DecimalMax("100") Double humidityPct) {
}
