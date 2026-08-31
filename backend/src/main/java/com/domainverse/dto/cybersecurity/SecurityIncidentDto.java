package com.domainverse.dto.cybersecurity;

import com.domainverse.entity.cybersecurity.SecurityIncident;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecurityIncidentDto {

    private Long id;
    private String incidentCode;
    private String title;
    private String description;
    private String severity;
    private String status;
    private String category;
    private Long reportedBy;
    private Long assignedTo;
    private LocalDateTime detectedAt;
    private LocalDateTime resolvedAt;
    private String impactAssessment;
    private String resolutionNotes;
    private String relatedThreatIds;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static SecurityIncidentDto fromEntity(SecurityIncident e) {
        if (e == null) return null;
        return SecurityIncidentDto.builder()
                .id(e.getId())
                .incidentCode(e.getIncidentCode())
                .title(e.getTitle())
                .description(e.getDescription())
                .severity(e.getSeverity() != null ? e.getSeverity().name() : null)
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .category(e.getCategory())
                .reportedBy(e.getReportedBy())
                .assignedTo(e.getAssignedTo())
                .detectedAt(e.getDetectedAt())
                .resolvedAt(e.getResolvedAt())
                .impactAssessment(e.getImpactAssessment())
                .resolutionNotes(e.getResolutionNotes())
                .relatedThreatIds(e.getRelatedThreatIds())
                .isActive(e.getIsActive())
                .createdAt(e.getCreatedAt())
                .build();
    }

    public boolean isActiveRecord() {
        return Boolean.TRUE.equals(isActive);
    }

    public String displayLabel() {
        return id != null ? ("#" + id) : "New";
    }

    public boolean hasId() {
        return id != null && id > 0;
    }

}
