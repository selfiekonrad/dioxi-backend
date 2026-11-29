package org.dioxi.backend.statistics;

import java.time.Instant;
import java.util.List;

// TODO: Adapt fields to the analyses in the report (e.g. indoor and outdoor averages)
public record StatisticsResponse(String deviceId, Instant from, Instant to, StatisticsInterval interval,
                                 List<Bucket> buckets) {

    public record Bucket(Instant start, double avgCo2Ppm, int maxCo2Ppm, long minutesAboveThreshold) {
    }
}
