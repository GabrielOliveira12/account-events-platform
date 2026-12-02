package com.project.transaction_history_service.application.service;

import com.project.transaction_history_service.application.event.TransactionEvent;
import com.project.transaction_history_service.application.port.out.TransactionHistoryRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class TransactionHistoryService {

    private final TransactionHistoryRepositoryPort repository;

    public TransactionHistoryService(TransactionHistoryRepositoryPort repository) {
        this.repository = repository;
    }

    public void save(TransactionEvent event) {
        Objects.requireNonNull(event, "O evento é obrigatório.");
        Objects.requireNonNull(event.eventId(), "O eventId é obrigatório.");
        Objects.requireNonNull(event.transactionId(), "O transactionId é obrigatório.");
        Objects.requireNonNull(event.accountId(), "O accountId é obrigatório.");
        Objects.requireNonNull(event.type(), "O tipo é obrigatório.");
        Objects.requireNonNull(event.amount(), "O valor é obrigatório.");
        Objects.requireNonNull(event.occurredAt(), "A data é obrigatória.");

        repository.save(event);
    }
}
