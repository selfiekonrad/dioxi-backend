package org.dioxi.backend.device;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateDeviceRequest(@NotBlank @Size(max = 64) String name) {
}
