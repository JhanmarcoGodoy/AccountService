package com.example.msaccounts.infrastructure.adapter.web.dto;

import java.math.BigDecimal;

 public record AccountRequest(
    String userId,
    String accountType,
    BigDecimal initialBalance
) {}