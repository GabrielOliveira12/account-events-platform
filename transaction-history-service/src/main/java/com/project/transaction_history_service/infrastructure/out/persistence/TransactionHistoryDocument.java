package com.project.transaction_history_service.infrastructure.out.persistence;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;
import java.time.Instant;

@Document(collection = "transactions")
public record TransactionHistoryDocument(@Id String eventId, String transactionId, String accountId, String destinationAccountId, String type,
         @Field(targetType = FieldType.DECIMAL128) BigDecimal amount, Instant occurredAt) { }
