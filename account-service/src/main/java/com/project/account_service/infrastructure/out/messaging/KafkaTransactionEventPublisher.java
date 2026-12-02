package com.project.account_service.infrastructure.out.messaging;

import com.project.account_service.application.event.TransactionEvent;
import com.project.account_service.application.port.out.TransactionEventPublisherPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class KafkaTransactionEventPublisher implements TransactionEventPublisherPort {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    public KafkaTransactionEventPublisher(KafkaTemplate<String, Object> kafkaTemplate,
                                          @Value("${app.kafka.transaction-topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    @Override
    public CompletableFuture<Void> publish(TransactionEvent event) {
        String key = event.accountId().toString();

        return kafkaTemplate.send(topic, key, event).thenAccept(result -> {
            // O envio foi confirmado pelo Kafka.
        });
    }
}
