package com.example.msaccounts.infrastructure.adapter.repository.mongo;

import com.example.msaccounts.domain.model.Account;
import com.example.msaccounts.domain.port.repository.AccountRepositoryPort;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class AccountMongoAdapter implements AccountRepositoryPort {

    private final ReactiveMongoAccountRepository mongoRepository;

    public AccountMongoAdapter(ReactiveMongoAccountRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public Flux<Account> findByUserId(String userId) {
        return mongoRepository.findByUserId(userId)
                .map(this::toDomainModel);
    }

    @Override
    public Mono<Account> save(Account account) {
        MongoAccountEntity entity = toEntity(account);
        return mongoRepository.save(entity)
                .map(this::toDomainModel);
    }

    // --- Mapeadores ---

    private Account toDomainModel(MongoAccountEntity entity) {
        return new Account(
            entity.id(),
            entity.userId(),
            entity.accountNumber(),
            entity.accountType(),
            entity.balance()
        );
    }

    private MongoAccountEntity toEntity(Account account) {
        return new MongoAccountEntity(
            account.id(),
            account.userId(),
            account.accountNumber(),
            account.accountType(),
            account.balance()
        );
    }
}