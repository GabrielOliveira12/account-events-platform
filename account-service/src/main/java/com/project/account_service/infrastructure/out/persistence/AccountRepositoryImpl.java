package com.project.account_service.infrastructure.out.persistence;

import com.project.account_service.application.port.out.AccountRepositoryPort;
import com.project.account_service.domain.model.Account;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AccountRepositoryImpl implements AccountRepositoryPort {

    private final SpringDataAccountRepository springDataAccountRepository;

    public AccountRepositoryImpl(SpringDataAccountRepository springDataAccountRepository) {
        this.springDataAccountRepository = springDataAccountRepository;
    }

    @Override
    public Account save(Account account) {
        AccountEntity entity = toEntity(account);
        AccountEntity savedEntity = springDataAccountRepository.save(entity);

        return toDomain(savedEntity);
    }

    @Override
    public List<Account> findAll() {
        return springDataAccountRepository.findAll()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Optional<Account> findById(UUID id) {
        return springDataAccountRepository.findById(id).map(this::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        springDataAccountRepository.deleteById(id);
    }

    private AccountEntity toEntity(Account account) {
        return new AccountEntity(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getStatus()
        );
    }

    private Account toDomain(AccountEntity accountEntity) {
        return new Account(
                accountEntity.getId(),
                accountEntity.getAccountNumber(),
                accountEntity.getBalance(),
                accountEntity.getStatus()
        );
    }
}
