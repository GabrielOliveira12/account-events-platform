package com.project.account_service.application.port.out;

import com.project.account_service.domain.model.Account;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AccountRepositoryPort {
    Account save(Account account);

    List<Account> findAll();

    Optional<Account> findById(UUID id);

    void deleteById(UUID id);
}
