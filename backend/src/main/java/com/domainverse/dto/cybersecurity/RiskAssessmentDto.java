package com.domainverse.dto.cybersecurity;

import com.domainverse.entity.cybersecurity.RiskAssessment;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiskAssessmentDto {

    private Long id;
    private String assessmentCode;
    private String title;
    private String scope;
    private String overallRisk;
    private String status;
    private Long assessedBy;
    private LocalDate assessmentDate;
    private String findings;
    private String recommendations;
    private LocalDate nextReviewDate;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static RiskAssessmentDto fromEntity(RiskAssessment e) {
        if (e == null) return null;
        return RiskAssessmentDto.builder()
                .id(e.getId())
                .assessmentCode(e.getAssessmentCode())
                .title(e.getTitle())
                .scope(e.getScope())
                .overallRisk(e.getOverallRisk() != null ? e.getOverallRisk().name() : null)
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .assessedBy(e.getAssessedBy())
                .assessmentDate(e.getAssessmentDate())
                .findings(e.getFindings())
                .recommendations(e.getRecommendations())
                .nextReviewDate(e.getNextReviewDate())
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
