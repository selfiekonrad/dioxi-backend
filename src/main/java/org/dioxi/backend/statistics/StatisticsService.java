package org.dioxi.backend.statistics;

import org.dioxi.backend.device.DeviceService;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

// Nothing is stored: the statistics are computed on every request via aggregation over readings.
@Service
public class StatisticsService {

    private final MongoTemplate mongoTemplate;
    private final DeviceService deviceService;

    public StatisticsService(MongoTemplate mongoTemplate, DeviceService deviceService) {
        this.mongoTemplate = mongoTemplate;
        this.deviceService = deviceService;
    }

    public StatisticsResponse compute(String deviceId, Instant from, Instant to, StatisticsInterval interval) {
        // TODO: unknown device → 404, from after to → 400
        // TODO: Aggregation: $match deviceId and time range, $group by $dateTrunc(measuredAt, interval), $sort
        throw new UnsupportedOperationException("not implemented yet");
    }
}
