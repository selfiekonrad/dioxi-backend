package org.dioxi.backend.alert;

import org.dioxi.backend.common.PageResponse;
import org.dioxi.backend.reading.Reading;
import org.springframework.stereotype.Service;

@Service
public class AlertService {

    static final int CO2_THRESHOLD_PPM = 1000;

    private final AlertRepository alertRepository;

    public AlertService(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    public PageResponse<AlertResponse> list(AlertState state, String deviceId, int page, int size) {
        // TODO: filter by state and deviceId, both optional (e.g. query methods or MongoTemplate with Criteria)
        throw new UnsupportedOperationException("not implemented yet");
    }

    public AlertResponse get(String alertId) {
        // TODO: unknown → 404
        throw new UnsupportedOperationException("not implemented yet");
    }

    public AlertResponse updateState(String alertId, UpdateAlertRequest request) {
        // TODO: unknown → 404, !state.canTransitionTo(new state) → 409, otherwise set state and updatedAt
        throw new UnsupportedOperationException("not implemented yet");
    }

    public void openIfNeeded(Reading reading) {
        // TODO: CO₂ above CO2_THRESHOLD_PPM and no open alert for the device yet → create alert
        // TODO: decide whether ACKNOWLEDGED counts as open; derive recommendation from reading.getOutdoor()
        throw new UnsupportedOperationException("not implemented yet");
    }
}
