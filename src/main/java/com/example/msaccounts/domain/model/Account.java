package com.example.msaccounts.domain.model;

import java.math.BigDecimal;


public record Account(
    String id,
    String userId,
    String accountNumber,
    String accountType,
    BigDecimal balance
) {}