package org.dioxi.backend.device;

import org.dioxi.backend.common.ApiException;
import org.dioxi.backend.common.PageResponse;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public PageResponse<DeviceResponse> list(int page, int size) {
        // TODO: map deviceRepository.findAll(PageRequest.of(page, size)) with DeviceResponse::from
        throw new UnsupportedOperationException("not implemented yet");
    }

    public DeviceCreatedResponse create(CreateDeviceRequest request) {

        if (deviceRepository.existsByName(request.name()))
            throw ApiException.conflict("The name '" + request.name() + "' already exists.");

        String apiKey = ApiKeys.generate();
        Device device = deviceRepository.save(new Device(request.name(), ApiKeys.hash(apiKey), Instant.now()));

        return DeviceCreatedResponse.from(device, apiKey);
    }

    public DeviceResponse get(String deviceId) {
        // TODO: unknown → 404
        throw new UnsupportedOperationException("not implemented yet");
    }

    public DeviceResponse update(String deviceId, UpdateDeviceRequest request) {
        // TODO: unknown → 404, name already taken → 409
        throw new UnsupportedOperationException("not implemented yet");
    }

    public void delete(String deviceId) {
        // TODO: unknown → 404; decide what happens to the device's readings and alerts
        throw new UnsupportedOperationException("not implemented yet");
    }

    public void checkApiKey(String deviceId, String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            throw ApiException.unauthorized("Header X-Device-Key is missing.");
        }

        Device keyOwner = deviceRepository.findByApiKeyHash(ApiKeys.hash(apiKey))
                .orElseThrow(() -> ApiException.unauthorized("Unknown API key."));

        if (keyOwner.getId().equals(deviceId)) {
            return;
        }
        if (!deviceRepository.existsById(deviceId)) {
            throw ApiException.notFound("Device '" + deviceId + "' not found.");
        }
        throw ApiException.forbidden("The API key belongs to another device.");
    }
}
