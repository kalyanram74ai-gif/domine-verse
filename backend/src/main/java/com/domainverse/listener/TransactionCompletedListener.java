package com.domainverse.listener;

import com.domainverse.event.TransactionCompletedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class TransactionCompletedListener {
    private static final Logger log = LoggerFactory.getLogger(TransactionCompletedListener.class);

    @Async
    @EventListener
    public void handle(TransactionCompletedEvent event) {
        log.info("Handling {} at {}", event.getClass().getSimpleName(), event.getOccurredAt());
        // Domain-specific side effects: notifications, audit, analytics
        process(event);
    }

    private void process(TransactionCompletedEvent event) {
        // Extension point for domain workflows
    }
}
