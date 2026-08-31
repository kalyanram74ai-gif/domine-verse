package com.domainverse.event;

import java.time.LocalDateTime;

public class PaymentFailedEvent {
    private final Long paymentId;
    private final Long userId;
    private final String reason;
    private final LocalDateTime occurredAt = LocalDateTime.now();

    public PaymentFailedEvent(Long paymentId, Long userId, String reason) {
        this.paymentId = paymentId;
        this.userId = userId;
        this.reason = reason;
    }

    public Long getPaymentId() { return paymentId; }
    public Long getUserId() { return userId; }
    public String getReason() { return reason; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
}
