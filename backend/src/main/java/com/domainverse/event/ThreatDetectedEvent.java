package com.domainverse.event;

import java.time.LocalDateTime;

public class ThreatDetectedEvent {
    private final Long threatId;
    private final String severity;
    private final String sourceIp;
    private final LocalDateTime occurredAt = LocalDateTime.now();

    public ThreatDetectedEvent(Long threatId, String severity, String sourceIp) {
        this.threatId = threatId;
        this.severity = severity;
        this.sourceIp = sourceIp;
    }

    public Long getThreatId() { return threatId; }
    public String getSeverity() { return severity; }
    public String getSourceIp() { return sourceIp; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
}
