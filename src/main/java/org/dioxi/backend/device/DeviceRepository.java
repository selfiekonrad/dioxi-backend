package org.dioxi.backend.device;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface DeviceRepository extends MongoRepository<Device, String> {

    boolean existsByName(String name);

    Optional<Device> findByApiKeyHash(String apiKeyHash);
}
