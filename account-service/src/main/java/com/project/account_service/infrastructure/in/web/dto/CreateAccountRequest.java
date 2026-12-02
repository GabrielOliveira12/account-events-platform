package com.project.account_service.infrastructure.in.web.dto;

import com.project.account_service.domain.model.AccountStatus;

import java.math.BigDecimal;

public record CreateAccountRequest(String accountNumber, BigDecimal balance, AccountStatus status) { }
