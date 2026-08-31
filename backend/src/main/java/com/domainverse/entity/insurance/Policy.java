package com.domainverse.entity.insurance;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "insurance_policys")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Policy extends BaseEntity {

    @Column(name = "policy_number", length = 50)
    private String policyNumber;

    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "policy_type", length = 50)
    private String policyType;

    @Column(name = "premium_amount", precision = 19, scale = 4)
    private BigDecimal premiumAmount;

    @Column(name = "coverage_amount", precision = 19, scale = 4)
    private BigDecimal coverageAmount;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private PolicyStatus status;

    @Column(name = "payment_frequency", length = 30)
    private String paymentFrequency;

    public enum PolicyStatus {
        ACTIVE, EXPIRED, PENDING, CANCELLED, LAPSED
    }

}