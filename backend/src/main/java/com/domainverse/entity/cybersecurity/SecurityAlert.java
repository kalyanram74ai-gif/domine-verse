package com.domainverse.entity.cybersecurity;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "cybersecurity_securityalerts", indexes = {
        @Index(name = "idx_cybersecurity_securityalert_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecurityAlert extends BaseEntity {

    @Column(name = "alert_code", length = 50)
    private String alertCode;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", length = 30)
    private AlertSeverity severity;

    @Column(name = "source", length = 100)
    private String source;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private AlertStatus status;

    @Column(name = "triggered_at")
    private LocalDateTime triggeredAt;

    @Column(name = "acknowledged_at")
    private LocalDateTime acknowledgedAt;

    @Column(name = "acknowledged_by")
    private Long acknowledgedBy;

    @Column(name = "related_incident_id")
    private Long relatedIncidentId;

    public enum AlertSeverity {
        INFO, LOW, MEDIUM, HIGH, CRITICAL
    }

    public enum AlertStatus {
        INFO, LOW, MEDIUM, HIGH, CRITICAL
    }

}