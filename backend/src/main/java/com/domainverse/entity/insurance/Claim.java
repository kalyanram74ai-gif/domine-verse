package com.domainverse.entity.insurance;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "insurance_claims")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Claim extends BaseEntity {

    @Column(name = "claim_number", length = 50)
    private String claimNumber;

    @Column(name = "policy_id")
    private Long policyId;

    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "claim_amount", precision = 19, scale = 4)
    private BigDecimal claimAmount;

    @Column(name = "approved_amount", precision = 19, scale = 4)
    private BigDecimal approvedAmount;

    @Column(name = "claim_type", length = 50)
    private String claimType;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private ClaimStatus status;

    @Column(name = "filed_date")
    private LocalDate filedDate;

    @Column(name = "resolved_date")
    private LocalDate resolvedDate;

    public enum ClaimStatus {
        SUBMITTED, UNDER_REVIEW, APPROVED, REJECTED, PAID, CLOSED
    }

}