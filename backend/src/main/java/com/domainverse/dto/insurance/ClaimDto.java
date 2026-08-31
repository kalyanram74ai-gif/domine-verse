package com.domainverse.dto.insurance;

import com.domainverse.entity.insurance.Claim;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClaimDto {

    private Long id;
    private String claimNumber;
    private Long policyId;
    private Long customerId;
    private BigDecimal claimAmount;
    private BigDecimal approvedAmount;
    private String claimType;
    private String description;
    private String status;
    private LocalDate filedDate;
    private LocalDate resolvedDate;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static ClaimDto fromEntity(Claim e) {
        if (e == null) return null;
        return ClaimDto.builder()
                .id(e.getId()),
                .claimNumber(e.getClaimNumber())
                .policyId(e.getPolicyId())
                .customerId(e.getCustomerId())
                .claimAmount(e.getClaimAmount())
                .approvedAmount(e.getApprovedAmount())
                .claimType(e.getClaimType())
                .description(e.getDescription())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .filedDate(e.getFiledDate())
                .resolvedDate(e.getResolvedDate())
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
