package com.domainverse.event;

import java.time.LocalDateTime;

public class TransactionCompletedEvent {
    private final Long transactionId;
    private final Long userId;
    private final java.math.BigDecimal amount;
    private final String reference;
    private final LocalDateTime occurredAt = LocalDateTime.now();

    public TransactionCompletedEvent(Long transactionId, Long userId, java.math.BigDecimal amount, String reference) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.amount = amount;
        this.reference = reference;
    }

    public Long getTransactionId() { return transactionId; }
    public Long getUserId() { return userId; }
    public java.math.BigDecimal getAmount() { return amount; }
    public String getReference() { return reference; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
}
