package com.domainverse.event;

import java.time.LocalDateTime;

public class ClaimSubmittedEvent {
    private final Long claimId;
    private final Long policyId;
    private final java.math.BigDecimal amount;
    private final LocalDateTime occurredAt = LocalDateTime.now();

    public ClaimSubmittedEvent(Long claimId, Long policyId, java.math.BigDecimal amount) {
        this.claimId = claimId;
        this.policyId = policyId;
        this.amount = amount;
    }

    public Long getClaimId() { return claimId; }
    public Long getPolicyId() { return policyId; }
    public java.math.BigDecimal getAmount() { return amount; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
}
