package com.domainverse.entity.embedded;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "embedded_devicealerts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceAlert extends BaseEntity {

    @Column(name = "device_id")
    private Long deviceId;

    @Column(name = "alert_type", length = 50)
    private String alertType;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", length = 30)
    private EmbedAlertSeverity severity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private EmbedAlertStatus status;

    @Column(name = "triggered_at")
    private LocalDateTime triggeredAt;

    public enum EmbedAlertSeverity {
        INFO, WARNING, CRITICAL
    }

    public enum EmbedAlertStatus {
        INFO, WARNING, CRITICAL
    }

}