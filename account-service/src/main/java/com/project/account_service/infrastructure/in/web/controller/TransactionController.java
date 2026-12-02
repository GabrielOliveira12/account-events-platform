package com.project.account_service.infrastructure.in.web.controller;

import com.project.account_service.application.event.TransactionEvent;
import com.project.account_service.application.port.in.TransactionUseCase;
import com.project.account_service.infrastructure.in.web.dto.CreateTransactionRequest;
import com.project.account_service.infrastructure.in.web.dto.TransactionResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/accounts/{accountId}/transactions")
public class TransactionController {

    private final TransactionUseCase transactionUseCase;

    public TransactionController(TransactionUseCase transactionUseCase) {
        this.transactionUseCase = transactionUseCase;
    }

    @PostMapping
    public ResponseEntity<TransactionResponse> create(@PathVariable("accountId") UUID accountId, @RequestBody CreateTransactionRequest request) {
        TransactionEvent event = transactionUseCase.create(accountId, request.type(), request.amount(), request.destinationAccountId());

        return ResponseEntity.ok(TransactionResponse.fromEvent(event));
    }
}
