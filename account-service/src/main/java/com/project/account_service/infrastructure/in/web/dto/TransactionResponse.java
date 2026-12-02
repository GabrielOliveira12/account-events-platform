package com.project.account_service.infrastructure.in.web.dto;

import com.project.account_service.application.event.TransactionEvent;
import com.project.account_service.domain.model.TransactionType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransactionResponse(UUID transactionId, UUID accountId, TransactionType type, BigDecimal amount,
                                  Instant occurredAt) {

    public static TransactionResponse fromEvent(TransactionEvent event) {
        return new TransactionResponse(event.transactionId(), event.accountId(), event.type(), event.amount(), event.occurredAt());
    }
}
