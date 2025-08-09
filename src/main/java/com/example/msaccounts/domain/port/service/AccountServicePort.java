package com.example.msaccounts.domain.port.service;

import com.example.msaccounts.domain.model.Account;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AccountServicePort {
    Flux<Account> findByUserId(String userId);

    Mono<Account> createAccount(Account account);
}