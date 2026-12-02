package com.project.account_service.application.port.in;

import com.project.account_service.domain.model.Account;
import com.project.account_service.domain.model.AccountStatus;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface AccountUseCase {
    Account create(String accountNumber, BigDecimal balance, AccountStatus status);

    List<Account> listAll();

    Account getById(UUID id);

    Account update(UUID id, BigDecimal balance, AccountStatus status);

    void delete(UUID id);
}
