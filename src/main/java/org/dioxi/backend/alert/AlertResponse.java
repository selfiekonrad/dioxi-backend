package org.dioxi.backend.alert;

import java.time.Instant;

public record AlertResponse(String id, String deviceId, String readingId, AlertState state, int co2Ppm,
                            String recommendation, Instant openedAt, Instant updatedAt) {

    public static AlertResponse from(Alert alert) {
        return new AlertResponse(alert.getId(), alert.getDeviceId(), alert.getReadingId(), alert.getState(),
                alert.getCo2Ppm(), alert.getRecommendation(), alert.getOpenedAt(), alert.getUpdatedAt());
    }
}
