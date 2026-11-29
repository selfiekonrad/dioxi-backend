package org.dioxi.backend.alert;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.dioxi.backend.common.PageResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// No POST: alerts are created only by the service.
@RestController
@RequestMapping("/api/v1/alerts")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @GetMapping
    public PageResponse<AlertResponse> list(@RequestParam(required = false) AlertState state,
                                            @RequestParam(required = false) String deviceId,
                                            @RequestParam(defaultValue = "0") @Min(0) int page,
                                            @RequestParam(defaultValue = "50") @Min(1) @Max(500) int size) {
        return alertService.list(state, deviceId, page, size);
    }

    @GetMapping("/{alertId}")
    public AlertResponse get(@PathVariable String alertId) {
        return alertService.get(alertId);
    }

    @PatchMapping("/{alertId}")
    public AlertResponse updateState(@PathVariable String alertId, @Valid @RequestBody UpdateAlertRequest request) {
        return alertService.updateState(alertId, request);
    }
}
