package org.dioxi.backend.reading;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

// No setters: a reading is a fact and is never changed after it has been saved.
@Document("readings")
public class Reading {

    @Id
    private String id;
    private String deviceId;
    private Instant measuredAt;
    private int co2Ppm;
    private double temperatureC;
    private double humidityPct;
    private OutdoorValues outdoor;

    public Reading(String deviceId, Instant measuredAt, int co2Ppm, double temperatureC, double humidityPct,
                   OutdoorValues outdoor) {
        this.deviceId = deviceId;
        this.measuredAt = measuredAt;
        this.co2Ppm = co2Ppm;
        this.temperatureC = temperatureC;
        this.humidityPct = humidityPct;
        this.outdoor = outdoor;
    }

    public String getId() {
        return id;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public Instant getMeasuredAt() {
        return measuredAt;
    }

    public int getCo2Ppm() {
        return co2Ppm;
    }

    public double getTemperatureC() {
        return temperatureC;
    }

    public double getHumidityPct() {
        return humidityPct;
    }

    public OutdoorValues getOutdoor() {
        return outdoor;
    }
}
