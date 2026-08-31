package com.domainverse.entity.cybersecurity;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "cybersecurity_threats", indexes = {
        @Index(name = "idx_cybersecurity_threat_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Threat extends BaseEntity {

    @Column(name = "threat_code", length = 50)
    private String threatCode;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "threat_type", length = 50)
    private String threatType;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", length = 30)
    private ThreatSeverity severity;

    @Column(name = "source_ip", length = 45)
    private String sourceIp;

    @Column(name = "target_system", length = 100)
    private String targetSystem;

    @Column(name = "detected_at")
    private LocalDateTime detectedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private ThreatStatus status;

    @Column(name = "risk_score")
    private Integer riskScore;

    @Column(name = "mitre_attack_id", length = 50)
    private String mitreAttackId;

    @Column(name = "indicators", columnDefinition = "TEXT")
    private String indicators;

    @Column(name = "affected_assets", length = 500)
    private String affectedAssets;

    public enum ThreatSeverity {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    public enum ThreatStatus {
        LOW, MEDIUM, HIGH, CRITICAL
    }

}