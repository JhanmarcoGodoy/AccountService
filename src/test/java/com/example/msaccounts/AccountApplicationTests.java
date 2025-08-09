package com.example.msaccounts;

import com.example.msaccounts.application.service.AccountService;
import com.example.msaccounts.domain.model.Account;
import com.example.msaccounts.domain.port.repository.AccountRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepositoryPort accountRepositoryPort;

    @InjectMocks
    private AccountService accountService;

    @Test
    @DisplayName("Debe devolver las cuentas de un usuario cuando existen")
    void findByUserId_shouldReturnAccounts_whenTheyExist() {
        Account account1 = new Account("acc-1", "user-123", "111-222", "Ahorros", new BigDecimal("1000.00"));
        Account account2 = new Account("acc-2", "user-123", "333-444", "Corriente", new BigDecimal("500.00"));

        when(accountRepositoryPort.findByUserId("user-123"))
                .thenReturn(Flux.just(account1, account2));

        Flux<Account> resultFlux = accountService.findByUserId("user-123");

        StepVerifier.create(resultFlux)
                .expectNextCount(2)
                .verifyComplete();
    }

    @Test
    @DisplayName("Debe devolver un flujo vacío cuando un usuario no tiene cuentas")
    void findByUserId_shouldReturnEmptyFlux_whenUserHasNoAccounts() {
        when(accountRepositoryPort.findByUserId(anyString())).thenReturn(Flux.empty());

        Flux<Account> resultFlux = accountService.findByUserId("user-456");

        StepVerifier.create(resultFlux)
                .expectNextCount(0)
                .verifyComplete();
    }

    @Test
    @DisplayName("Debe crear una nueva cuenta exitosamente")
    void createAccount_shouldReturnSavedAccount() {
        Account accountToCreate = new Account(
                null,
                "user-789",
                UUID.randomUUID().toString(),
                "Ahorros",
                BigDecimal.ZERO
        );

        Account savedAccount = new Account(
                "acc-saved-id",
                accountToCreate.userId(),
                accountToCreate.accountNumber(),
                accountToCreate.accountType(),
                accountToCreate.balance()
        );

        when(accountRepositoryPort.save(any(Account.class)))
                .thenReturn(Mono.just(savedAccount));

        Mono<Account> resultMono = accountService.createAccount(accountToCreate);

        StepVerifier.create(resultMono)
                .expectNextMatches(createdAccount ->
                        createdAccount.id().equals("acc-saved-id") &&
                        createdAccount.userId().equals("user-789")
                )
                .verifyComplete();
    }
}
