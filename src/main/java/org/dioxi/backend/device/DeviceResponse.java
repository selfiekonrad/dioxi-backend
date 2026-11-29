package org.dioxi.backend.device;

import java.time.Instant;

public record DeviceResponse(String id, String name, Instant createdAt) {

    public static DeviceResponse from(Device device) {
        return new DeviceResponse(device.getId(), device.getName(), device.getCreatedAt());
    }
}
