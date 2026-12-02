package com.project.account_service.application.service;

import com.project.account_service.application.exception.AccountNotFoundException;
import com.project.account_service.application.port.in.AccountUseCase;
import com.project.account_service.application.port.out.AccountRepositoryPort;
import com.project.account_service.domain.model.Account;
import com.project.account_service.domain.model.AccountStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class AccountService implements AccountUseCase {

    private final AccountRepositoryPort repositoryPort;

    public AccountService(AccountRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public Account create(String accountNumber, BigDecimal balance, AccountStatus status) {
        Account account = new Account(UUID.randomUUID(), accountNumber, balance, status);
        return repositoryPort.save(account);
    }

    @Override
    public List<Account> listAll() {
        return repositoryPort.findAll();
    }

    @Override
    public Account getById(UUID id) {
        return repositoryPort.findById(id).orElseThrow(
                () -> new AccountNotFoundException(id)
        );
    }

    @Override
    public Account update(UUID id, BigDecimal balance, AccountStatus status) {

        Account existingAccount = getById(id);

        Account updatedAccount = new Account(
                existingAccount.getId(),
                existingAccount.getAccountNumber(),
                balance,
                status
        );

        return repositoryPort.save(updatedAccount);

    }

    @Override
    public void delete(UUID id) {
        getById(id);
        repositoryPort.deleteById(id);
    }
}
