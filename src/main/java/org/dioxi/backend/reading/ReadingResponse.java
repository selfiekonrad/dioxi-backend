package org.dioxi.backend.reading;

import java.time.Instant;

public record ReadingResponse(String id, String deviceId, Instant measuredAt, int co2Ppm, double temperatureC,
                              double humidityPct, OutdoorValues outdoor) {

    public static ReadingResponse from(Reading reading) {
        return new ReadingResponse(reading.getId(), reading.getDeviceId(), reading.getMeasuredAt(),
                reading.getCo2Ppm(), reading.getTemperatureC(), reading.getHumidityPct(), reading.getOutdoor());
    }
}
