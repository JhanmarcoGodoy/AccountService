package com.example.msaccounts.infrastructure.config;

import com.example.msaccounts.application.service.AccountService;
import com.example.msaccounts.domain.port.repository.AccountRepositoryPort;
import com.example.msaccounts.domain.port.service.AccountServicePort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public AccountServicePort accountServicePort(AccountRepositoryPort accountRepositoryPort) {
        return new AccountService(accountRepositoryPort);
    }
}