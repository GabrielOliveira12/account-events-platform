package com.project.transaction_history_service.application.event;

import java.math.BigDecimal;
import java.time.Instant;

public record TransactionEvent(
        String eventId,
        String transactionId,
        String accountId,
        String destinationAccountId,
        String type,
        BigDecimal amount,
        Instant occurredAt) { }
