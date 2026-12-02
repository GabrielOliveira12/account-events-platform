package com.project.account_service.infrastructure.in.web.dto;

import com.project.account_service.domain.model.Account;
import com.project.account_service.domain.model.AccountStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record AccountResponse(UUID id, String accountNumber, BigDecimal balance, AccountStatus status) {
    public static AccountResponse fromDomain(Account account) {
        return new AccountResponse(account.getId(), account.getAccountNumber(), account.getBalance(), account.getStatus());
    }
}
