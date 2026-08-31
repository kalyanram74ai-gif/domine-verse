package com.domainverse.entity.cybersecurity;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "cybersecurity_riskassessments", indexes = {
        @Index(name = "idx_cybersecurity_riskassessment_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiskAssessment extends BaseEntity {

    @Column(name = "assessment_code", length = 50)
    private String assessmentCode;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "scope", length = 500)
    private String scope;

    @Enumerated(EnumType.STRING)
    @Column(name = "overall_risk", length = 30)
    private RiskLevel overallRisk;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private AssessmentStatus status;

    @Column(name = "assessed_by")
    private Long assessedBy;

    @Column(name = "assessment_date")
    private LocalDate assessmentDate;

    @Column(name = "findings", columnDefinition = "TEXT")
    private String findings;

    @Column(name = "recommendations", columnDefinition = "TEXT")
    private String recommendations;

    @Column(name = "next_review_date")
    private LocalDate nextReviewDate;

    public enum AssessmentStatus {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    public enum RiskLevel {
        LOW, MEDIUM, HIGH, CRITICAL
    }

}