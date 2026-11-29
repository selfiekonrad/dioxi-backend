package org.dioxi.backend.reading;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.Instant;
import java.util.Optional;

public interface ReadingRepository extends MongoRepository<Reading, String> {

    Page<Reading> findByDeviceIdAndMeasuredAtBetween(String deviceId, Instant from, Instant to, Pageable pageable);

    Optional<Reading> findByIdAndDeviceId(String id, String deviceId);
}
