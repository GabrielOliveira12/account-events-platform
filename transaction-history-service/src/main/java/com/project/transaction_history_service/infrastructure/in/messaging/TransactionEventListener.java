package com.project.transaction_history_service.infrastructure.in.messaging;

import com.project.transaction_history_service.application.event.TransactionEvent;
import com.project.transaction_history_service.application.service.TransactionHistoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TransactionEventListener {

    private static final Logger log = LoggerFactory.getLogger(TransactionEventListener.class);

    private final TransactionHistoryService service;

    public TransactionEventListener(TransactionHistoryService service) {
        this.service = service;
    }

    @KafkaListener(topics = "${app.kafka.transaction-topic}")
    public void consume(TransactionEvent event) {
        service.save(event);

        log.info("Evento salvo no histórico. eventId={}, transactionId={}", event.eventId(), event.transactionId());
    }
}
