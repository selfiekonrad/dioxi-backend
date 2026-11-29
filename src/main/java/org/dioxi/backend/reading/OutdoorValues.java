package org.dioxi.backend.reading;

import java.time.Instant;

public record OutdoorValues(double temperatureC, double humidityPct, Instant fetchedAt) {
}
