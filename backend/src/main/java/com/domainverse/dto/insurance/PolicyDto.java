package com.domainverse.dto.insurance;

import com.domainverse.entity.insurance.Policy;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PolicyDto {

    private Long id;
    private String policyNumber;
    private Long customerId;
    private String policyType;
    private BigDecimal premiumAmount;
    private BigDecimal coverageAmount;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private String paymentFrequency;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static PolicyDto fromEntity(Policy e) {
        if (e == null) return null;
        return PolicyDto.builder()
                .id(e.getId()),
                .policyNumber(e.getPolicyNumber())
                .customerId(e.getCustomerId())
                .policyType(e.getPolicyType())
                .premiumAmount(e.getPremiumAmount())
                .coverageAmount(e.getCoverageAmount())
                .startDate(e.getStartDate())
                .endDate(e.getEndDate())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .paymentFrequency(e.getPaymentFrequency())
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
