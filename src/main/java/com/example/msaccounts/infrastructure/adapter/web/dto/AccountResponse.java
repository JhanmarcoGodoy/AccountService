package com.example.msaccounts.infrastructure.adapter.web.dto;

import java.math.BigDecimal;

// DTO para las respuestas de la API.
public record AccountResponse(
    String id,
    String accountNumber,
    String accountType,
    BigDecimal balance
) {}