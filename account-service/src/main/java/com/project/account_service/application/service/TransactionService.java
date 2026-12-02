package com.project.account_service.application.service;

import com.project.account_service.application.event.TransactionEvent;
import com.project.account_service.application.exception.AccountNotFoundException;
import com.project.account_service.application.port.in.TransactionUseCase;
import com.project.account_service.application.port.out.AccountRepositoryPort;
import com.project.account_service.domain.model.Account;
import com.project.account_service.domain.model.TransactionType;
import jakarta.transaction.Transactional;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Service
public class TransactionService implements TransactionUseCase {

    private final AccountRepositoryPort accountRepository;
    private final ApplicationEventPublisher applicationEventPublisher;

    public TransactionService(AccountRepositoryPort accountRepositoryPort, AccountRepositoryPort accountRepository, ApplicationEventPublisher applicationEventPublisher) {
        this.accountRepository = accountRepository;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    @Transactional
    public TransactionEvent create(UUID accountId, TransactionType type, BigDecimal amount, UUID destinationAccountId) {
        if (type == null) {
            throw new IllegalArgumentException("O tipo da transação é obrigatório.");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor da transação deve ser maior que zero");
        }

        Account account = accountRepository.findById(accountId).orElseThrow(() -> new AccountNotFoundException(accountId));

        if (account.getBalance() == null) {
            throw new IllegalArgumentException("A conta não possui um saldo válido");
        }

        BigDecimal newBalance;

        switch (type) {
            case DEPOSIT -> {
                newBalance = account.getBalance().add(amount);
            }

            case WITHDRAWAL -> {
                if (account.getBalance().compareTo(amount) < 0) {
                    throw new IllegalArgumentException("Saldo insuficiente.");
                }

                newBalance = account.getBalance().subtract(amount);
            }

            case PURCHASE, TRANSFER -> {
                throw new IllegalArgumentException(
                        "O tipo de transação ainda não foi implementado: " + type
                );
            }

            default -> {
                throw new IllegalArgumentException(
                        "Tipo de transação não suportado: " + type
                );
            }
        }

        if (destinationAccountId != null) {
            throw new IllegalArgumentException(
                    "Conta de destino não é utilizada para este tipo de transação."
            );
        }

        Account updatedAccount = new Account(
                account.getId(),
                account.getAccountNumber(),
                newBalance,
                account.getStatus()
        );

        accountRepository.save(updatedAccount);

        TransactionEvent event = new TransactionEvent(
                UUID.randomUUID(),
                UUID.randomUUID(),
                account.getId(),
                null,
                type,
                amount,
                Instant.now()
        );

        applicationEventPublisher.publishEvent(event);

        return event;
    }
}
