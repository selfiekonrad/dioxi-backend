package org.dioxi.backend.alert;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("alerts")
public class Alert {

    @Id
    private String id;
    private String deviceId;
    private String readingId;
    private AlertState state;
    private int co2Ppm;
    private String recommendation;
    private Instant openedAt;
    private Instant updatedAt;

    public Alert(String deviceId, String readingId, AlertState state, int co2Ppm, String recommendation,
                 Instant openedAt, Instant updatedAt) {
        this.deviceId = deviceId;
        this.readingId = readingId;
        this.state = state;
        this.co2Ppm = co2Ppm;
        this.recommendation = recommendation;
        this.openedAt = openedAt;
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public String getReadingId() {
        return readingId;
    }

    public AlertState getState() {
        return state;
    }

    public void setState(AlertState state) {
        this.state = state;
    }

    public int getCo2Ppm() {
        return co2Ppm;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public Instant getOpenedAt() {
        return openedAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
