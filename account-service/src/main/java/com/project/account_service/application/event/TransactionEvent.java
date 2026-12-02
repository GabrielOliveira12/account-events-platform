package com.project.account_service.application.event;

import com.project.account_service.domain.model.TransactionType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransactionEvent(UUID eventId, UUID transactionId, UUID accountId, UUID destinationAccountId,
                               TransactionType type, BigDecimal amount, Instant occurredAt) {
}
