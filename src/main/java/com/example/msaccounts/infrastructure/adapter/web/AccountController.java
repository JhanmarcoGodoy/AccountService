package com.example.msaccounts.infrastructure.adapter.web;

import com.example.msaccounts.domain.model.Account;
import com.example.msaccounts.domain.port.service.AccountServicePort;
import com.example.msaccounts.infrastructure.adapter.web.dto.AccountRequest;
import com.example.msaccounts.infrastructure.adapter.web.dto.AccountResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountServicePort accountServicePort;

    public AccountController(AccountServicePort accountServicePort) {
        this.accountServicePort = accountServicePort;
    }

    @GetMapping("/user/{userId}")
    public Flux<AccountResponse> getAccountsByUserId(@PathVariable String userId) {
        return accountServicePort.findByUserId(userId)
                .map(this::toResponse);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<AccountResponse> createAccount(@RequestBody AccountRequest request) {
        Account accountToCreate = new Account(
            null, // El ID lo genera la BD
            request.userId(),
            UUID.randomUUID().toString(), // Generamos un número de cuenta único
            request.accountType(),
            request.initialBalance() != null ? request.initialBalance() : BigDecimal.ZERO
        );

        return accountServicePort.createAccount(accountToCreate)
                .map(this::toResponse);
    }

    private AccountResponse toResponse(Account account) {
        return new AccountResponse(
            account.id(),
            account.accountNumber(),
            account.accountType(),
            account.balance()
        );
    }
}