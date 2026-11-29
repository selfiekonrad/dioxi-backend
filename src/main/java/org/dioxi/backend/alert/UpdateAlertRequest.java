package org.dioxi.backend.alert;

import jakarta.validation.constraints.NotNull;

public record UpdateAlertRequest(@NotNull AlertState state) {
}
