package com.project.account_service.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public class Account {
    private final UUID id;
    private final String accountNumber;
    private BigDecimal balance;
    private AccountStatus status;

    public Account(UUID id, String numberAccount, BigDecimal balance, AccountStatus status) {

        if (id == null) {
            throw new IllegalArgumentException("O ID é obrigatório.");
        }

        if (numberAccount == null) {
            throw new IllegalArgumentException("O numero da conta é obrigatório.");
        }

        if (status == null) {
            throw new IllegalArgumentException("O status é obrigatório.");
        }

        this.id = id;
        this.accountNumber = numberAccount;
        this.balance = balance;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }
}
