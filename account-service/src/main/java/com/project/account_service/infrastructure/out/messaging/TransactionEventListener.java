package com.project.account_service.infrastructure.out.messaging;

import com.project.account_service.application.event.TransactionEvent;
import com.project.account_service.application.port.out.TransactionEventPublisherPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class TransactionEventListener {

    private static final Logger log = LoggerFactory.getLogger(TransactionEventListener.class);

    private final TransactionEventPublisherPort eventPublisher;

    public TransactionEventListener(TransactionEventPublisherPort eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onTransactionCompleted(TransactionEvent event) {
        try {
            eventPublisher.publish(event).whenComplete((result, exception) -> {
                if (exception != null) {
                    log.error("Falha ao publicar evento. eventId={}", event.eventId(), exception);
                } else {
                    log.info("Evento publicado. eventId={}", event.eventId());
                }
            });
        } catch (RuntimeException exception) {
            log.error("Não foi possível iniciar o envio. eventId={}", event.eventId(), exception);
        }
    }
}
