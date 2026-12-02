package com.project.account_service.application.port.in;

import com.project.account_service.application.event.TransactionEvent;
import com.project.account_service.domain.model.TransactionType;

import java.math.BigDecimal;
import java.util.UUID;

public interface TransactionUseCase {
    TransactionEvent create(UUID accountId, TransactionType type, BigDecimal amount, UUID destinationAccountId);
}
