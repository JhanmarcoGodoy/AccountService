package com.example.msaccounts.infrastructure.adapter.repository.mongo;

import java.math.BigDecimal;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "accounts")
public record MongoAccountEntity(
    @Id String id,
    String userId,
    String accountNumber,
    String accountType,
    BigDecimal balance
) {}