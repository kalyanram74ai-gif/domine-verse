package com.domainverse.entity.networking;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "networking_networkdevices", indexes = {
        @Index(name = "idx_networking_networkdevice_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NetworkDevice extends BaseEntity {

    @Column(name = "device_code", length = 50)
    private String deviceCode;

    @Column(name = "hostname", length = 100)
    private String hostname;

    @Enumerated(EnumType.STRING)
    @Column(name = "device_type", length = 30)
    private DeviceType deviceType;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "mac_address", length = 20)
    private String macAddress;

    @Column(name = "manufacturer", length = 100)
    private String manufacturer;

    @Column(name = "model", length = 100)
    private String model;

    @Column(name = "firmware_version", length = 50)
    private String firmwareVersion;

    @Column(name = "location", length = 150)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private DeviceStatus status;

    @Column(name = "last_seen_at")
    private LocalDateTime lastSeenAt;

    @Column(name = "uptime_seconds")
    private Long uptimeSeconds;

    @Column(name = "cpu_usage")
    private Double cpuUsage;

    @Column(name = "memory_usage")
    private Double memoryUsage;

    @Column(name = "notes", length = 500)
    private String notes;

    public enum DeviceStatus {
        ROUTER, SWITCH, FIREWALL, SERVER, ACCESS_POINT, LOAD_BALANCER, GATEWAY
    }

    public enum DeviceType {
        ROUTER, SWITCH, FIREWALL, SERVER, ACCESS_POINT, LOAD_BALANCER, GATEWAY
    }

}