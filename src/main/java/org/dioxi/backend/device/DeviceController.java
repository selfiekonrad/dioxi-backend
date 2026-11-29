package org.dioxi.backend.device;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.dioxi.backend.common.PageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping
    public PageResponse<DeviceResponse> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                             @RequestParam(defaultValue = "50") @Min(1) @Max(500) int size) {
        return deviceService.list(page, size);
    }

    @PostMapping
    public ResponseEntity<DeviceCreatedResponse> create(@Valid @RequestBody CreateDeviceRequest request) {
        DeviceCreatedResponse created = deviceService.create(request);
        URI location = UriComponentsBuilder.fromPath("/api/v1/devices/{deviceId}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/{deviceId}")
    public DeviceResponse get(@PathVariable String deviceId) {
        return deviceService.get(deviceId);
    }

    @PatchMapping("/{deviceId}")
    public DeviceResponse update(@PathVariable String deviceId, @Valid @RequestBody UpdateDeviceRequest request) {
        return deviceService.update(deviceId, request);
    }

    @DeleteMapping("/{deviceId}")
    public ResponseEntity<Void> delete(@PathVariable String deviceId) {
        deviceService.delete(deviceId);
        return ResponseEntity.noContent().build();
    }
}
