package com.domainverse.entity.embedded;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "embedded_embeddeddevices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmbeddedDevice extends BaseEntity {

    @Column(name = "device_code", length = 50)
    private String deviceCode;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "device_type", length = 50)
    private String deviceType;

    @Column(name = "serial_number", length = 50)
    private String serialNumber;

    @Column(name = "firmware_version", length = 30)
    private String firmwareVersion;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private EmbedStatus status;

    @Column(name = "location", length = 150)
    private String location;

    @Column(name = "last_seen_at")
    private LocalDateTime lastSeenAt;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    public enum EmbedStatus {
        ONLINE, OFFLINE, MAINTENANCE, ERROR
    }

}