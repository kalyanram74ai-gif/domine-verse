package com.domainverse.entity.cybersecurity;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "cybersecurity_securityincidents", indexes = {
        @Index(name = "idx_cybersecurity_securityincident_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecurityIncident extends BaseEntity {

    @Column(name = "incident_code", length = 50)
    private String incidentCode;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", length = 30)
    private IncidentSeverity severity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private IncidentStatus status;

    @Column(name = "category", length = 50)
    private String category;

    @Column(name = "reported_by")
    private Long reportedBy;

    @Column(name = "assigned_to")
    private Long assignedTo;

    @Column(name = "detected_at")
    private LocalDateTime detectedAt;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    @Column(name = "impact_assessment", columnDefinition = "TEXT")
    private String impactAssessment;

    @Column(name = "resolution_notes", columnDefinition = "TEXT")
    private String resolutionNotes;

    @Column(name = "related_threat_ids", length = 255)
    private String relatedThreatIds;

    public enum IncidentSeverity {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    public enum IncidentStatus {
        LOW, MEDIUM, HIGH, CRITICAL
    }

}