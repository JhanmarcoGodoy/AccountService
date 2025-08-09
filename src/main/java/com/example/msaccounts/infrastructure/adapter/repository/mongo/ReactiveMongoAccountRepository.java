package com.example.msaccounts.infrastructure.adapter.repository.mongo;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface ReactiveMongoAccountRepository extends ReactiveMongoRepository<MongoAccountEntity, String> {
    Flux<MongoAccountEntity> findByUserId(String userId);
}