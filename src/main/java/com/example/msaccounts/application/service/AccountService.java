package com.example.msaccounts.application.service;

import com.example.msaccounts.domain.model.Account;
import com.example.msaccounts.domain.port.repository.AccountRepositoryPort;
import com.example.msaccounts.domain.port.service.AccountServicePort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class AccountService implements AccountServicePort {

    private final AccountRepositoryPort accountRepositoryPort;

    public AccountService(AccountRepositoryPort accountRepositoryPort) {
        this.accountRepositoryPort = accountRepositoryPort;
    }

    @Override
    public Flux<Account> findByUserId(String userId) {
        return accountRepositoryPort.findByUserId(userId);
    }

    @Override
    public Mono<Account> createAccount(Account account) {

        return accountRepositoryPort.save(account);
    }
}