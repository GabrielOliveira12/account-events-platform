package com.project.transaction_history_service.infrastructure.out.persistence;

import com.project.transaction_history_service.application.event.TransactionEvent;
import com.project.transaction_history_service.application.port.out.TransactionHistoryRepositoryPort;
import org.springframework.stereotype.Repository;

@Repository
public class TransactionHistoryRepositoryImpl implements TransactionHistoryRepositoryPort {

    private final SpringDataTransactionHistoryRepository repository;

    public TransactionHistoryRepositoryImpl(SpringDataTransactionHistoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(TransactionEvent event) {
        TransactionHistoryDocument document = new TransactionHistoryDocument(event.eventId(),
                event.transactionId(), event.accountId(), event.destinationAccountId(), event.type(),
                event.amount(), event.occurredAt());

        repository.save(document);
    }
}
