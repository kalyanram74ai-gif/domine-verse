package com.domainverse.listener;

import com.domainverse.event.PaymentFailedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class PaymentFailedListener {
    private static final Logger log = LoggerFactory.getLogger(PaymentFailedListener.class);

    @Async
    @EventListener
    public void handle(PaymentFailedEvent event) {
        log.info("Handling {} at {}", event.getClass().getSimpleName(), event.getOccurredAt());
        // Domain-specific side effects: notifications, audit, analytics
        process(event);
    }

    private void process(PaymentFailedEvent event) {
        // Extension point for domain workflows
    }
}
