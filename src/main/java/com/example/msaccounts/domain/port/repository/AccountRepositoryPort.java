package com.example.msaccounts.domain.port.repository;

import com.example.msaccounts.domain.model.Account;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AccountRepositoryPort {
    Flux<Account> findByUserId(String userId);

    Mono<Account> save(Account account);
}