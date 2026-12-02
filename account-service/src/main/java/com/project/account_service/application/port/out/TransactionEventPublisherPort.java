package com.project.account_service.application.port.out;

import com.project.account_service.application.event.TransactionEvent;

import java.util.concurrent.CompletableFuture;

public interface TransactionEventPublisherPort {
    CompletableFuture<Void> publish(TransactionEvent event);
}
