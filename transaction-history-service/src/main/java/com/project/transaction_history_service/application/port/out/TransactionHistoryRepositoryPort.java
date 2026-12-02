package com.project.transaction_history_service.application.port.out;

import com.project.transaction_history_service.application.event.TransactionEvent;

public interface TransactionHistoryRepositoryPort {
    void save(TransactionEvent event);
}
