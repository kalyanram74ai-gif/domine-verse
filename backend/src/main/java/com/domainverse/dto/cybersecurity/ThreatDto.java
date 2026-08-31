package com.domainverse.dto.cybersecurity;

import com.domainverse.entity.cybersecurity.Threat;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ThreatDto {

    private Long id;
    private String threatCode;
    private String title;
    private String description;
    private String threatType;
    private String severity;
    private String sourceIp;
    private String targetSystem;
    private LocalDateTime detectedAt;
    private String status;
    private Integer riskScore;
    private String mitreAttackId;
    private String indicators;
    private String affectedAssets;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static ThreatDto fromEntity(Threat e) {
        if (e == null) return null;
        return ThreatDto.builder()
                .id(e.getId())
                .threatCode(e.getThreatCode())
                .title(e.getTitle())
                .description(e.getDescription())
                .threatType(e.getThreatType())
                .severity(e.getSeverity() != null ? e.getSeverity().name() : null)
                .sourceIp(e.getSourceIp())
                .targetSystem(e.getTargetSystem())
                .detectedAt(e.getDetectedAt())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .riskScore(e.getRiskScore())
                .mitreAttackId(e.getMitreAttackId())
                .indicators(e.getIndicators())
                .affectedAssets(e.getAffectedAssets())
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
