package org.dioxi.backend.reading;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.dioxi.backend.common.PageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.Instant;

@RestController
@RequestMapping("/api/v1/devices/{deviceId}/readings")
public class ReadingController {

    private final ReadingService readingService;

    public ReadingController(ReadingService readingService) {
        this.readingService = readingService;
    }

    // Header is optional so that a missing key results in a 401 from the service instead of Spring's 400.
    @PostMapping
    public ResponseEntity<ReadingResponse> create(@PathVariable String deviceId,
                                                  @RequestHeader(name = "X-Device-Key", required = false) String deviceKey,
                                                  @Valid @RequestBody CreateReadingRequest request) {
        ReadingResponse created = readingService.create(deviceId, deviceKey, request);
        URI location = UriComponentsBuilder.fromPath("/api/v1/devices/{deviceId}/readings/{readingId}")
                .buildAndExpand(deviceId, created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping
    public PageResponse<ReadingResponse> list(@PathVariable String deviceId,
                                              @RequestParam(required = false) Instant from,
                                              @RequestParam(required = false) Instant to,
                                              @RequestParam(defaultValue = "0") @Min(0) int page,
                                              @RequestParam(defaultValue = "50") @Min(1) @Max(500) int size) {
        return readingService.list(deviceId, from, to, page, size);
    }

    @GetMapping("/{readingId}")
    public ReadingResponse get(@PathVariable String deviceId, @PathVariable String readingId) {
        return readingService.get(deviceId, readingId);
    }
}
