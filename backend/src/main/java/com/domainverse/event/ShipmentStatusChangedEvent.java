package com.domainverse.event;

import java.time.LocalDateTime;

public class ShipmentStatusChangedEvent {
    private final Long shipmentId;
    private final String oldStatus;
    private final String newStatus;
    private final LocalDateTime occurredAt = LocalDateTime.now();

    public ShipmentStatusChangedEvent(Long shipmentId, String oldStatus, String newStatus) {
        this.shipmentId = shipmentId;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
    }

    public Long getShipmentId() { return shipmentId; }
    public String getOldStatus() { return oldStatus; }
    public String getNewStatus() { return newStatus; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
}
