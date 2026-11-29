package org.dioxi.backend.reading;

import org.dioxi.backend.alert.AlertService;
import org.dioxi.backend.common.ApiException;
import org.dioxi.backend.common.PageResponse;
import org.dioxi.backend.device.DeviceService;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class ReadingService {

    private final ReadingRepository readingRepository;
    private final DeviceService deviceService;
    private final AlertService alertService;

    public ReadingService(ReadingRepository readingRepository, DeviceService deviceService,
                          AlertService alertService) {
        this.readingRepository = readingRepository;
        this.deviceService = deviceService;
        this.alertService = alertService;
    }

    public ReadingResponse create(String deviceId, String deviceKey, CreateReadingRequest request) {
        deviceService.checkApiKey(deviceId, deviceKey);

        // todo: outdoor stuff + outdoor api weather not available -> null and so on
        Reading reading = readingRepository.save(
                new Reading(deviceId, request.measuredAt() == null ? Instant.now() : request.measuredAt(),
                        request.co2Ppm(), request.temperatureC(), request.humidityPct(), null));

        // todo: implement
        //alertService.openIfNeeded(reading);
        return ReadingResponse.from(reading);
    }

    public PageResponse<ReadingResponse> list(String deviceId, Instant from, Instant to, int page, int size) {
        // TODO: unknown device → 404, from after to → 400; set sensible defaults for missing bounds, sort by measuredAt
        throw new UnsupportedOperationException("not implemented yet");
    }

    public ReadingResponse get(String deviceId, String readingId) {
        // TODO: readingRepository.findByIdAndDeviceId, otherwise 404
        throw new UnsupportedOperationException("not implemented yet");
    }
}
