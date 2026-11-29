package org.dioxi.backend.device;

import java.time.Instant;

// Only the response to POST /devices contains the API key in plain text.
public record DeviceCreatedResponse(String id, String name, Instant createdAt, String apiKey) {

    public static DeviceCreatedResponse from(Device device, String apiKey) {
        return new DeviceCreatedResponse(device.getId(), device.getName(), device.getCreatedAt(), apiKey);
    }
}
