package com.project.account_service.infrastructure.in.web.dto;

import com.project.account_service.domain.model.TransactionType;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateTransactionRequest(TransactionType type, BigDecimal amount, UUID destinationAccountId) {

}
