package com.domainverse.event;

import java.time.LocalDateTime;

public class DeviceOfflineEvent {
    private final Long deviceId;
    private final String deviceCode;
    private final java.time.LocalDateTime lastSeen;
    private final LocalDateTime occurredAt = LocalDateTime.now();

    public DeviceOfflineEvent(Long deviceId, String deviceCode, java.time.LocalDateTime lastSeen) {
        this.deviceId = deviceId;
        this.deviceCode = deviceCode;
        this.lastSeen = lastSeen;
    }

    public Long getDeviceId() { return deviceId; }
    public String getDeviceCode() { return deviceCode; }
    public java.time.LocalDateTime getLastSeen() { return lastSeen; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
}
