package com.domainverse.entity.legal;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "legal_legalcases")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegalCase extends BaseEntity {

    @Column(name = "case_number", length = 50)
    private String caseNumber;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "client_id")
    private Long clientId;

    @Column(name = "lawyer_id")
    private Long lawyerId;

    @Column(name = "case_type", length = 50)
    private String caseType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private CaseStatus status;

    @Column(name = "filing_date")
    private LocalDate filingDate;

    @Column(name = "court_name", length = 150)
    private String courtName;

    @Column(name = "priority", length = 20)
    private String priority;

    public enum CaseStatus {
        OPEN, IN_PROGRESS, PENDING, CLOSED, APPEALED
    }

}