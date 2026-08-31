package com.domainverse.entity.networking;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "networking_networkalerts", indexes = {
        @Index(name = "idx_networking_networkalert_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NetworkAlert extends BaseEntity {

    @Column(name = "alert_code", length = 50)
    private String alertCode;

    @Column(name = "device_id")
    private Long deviceId;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", length = 30)
    private NetAlertSeverity severity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private NetAlertStatus status;

    @Column(name = "metric_name", length = 50)
    private String metricName;

    @Column(name = "metric_value")
    private Double metricValue;

    @Column(name = "threshold")
    private Double threshold;

    @Column(name = "triggered_at")
    private LocalDateTime triggeredAt;

    public enum NetAlertSeverity {
        INFO, WARNING, CRITICAL
    }

    public enum NetAlertStatus {
        INFO, WARNING, CRITICAL
    }

}