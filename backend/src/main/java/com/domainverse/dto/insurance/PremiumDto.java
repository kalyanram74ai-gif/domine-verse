package com.domainverse.dto.insurance;

import com.domainverse.entity.insurance.Premium;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PremiumDto {

    private Long id;
    private Long policyId;
    private BigDecimal amount;
    private LocalDate dueDate;
    private LocalDate paidDate;
    private String status;
    private String paymentMethod;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static PremiumDto fromEntity(Premium e) {
        if (e == null) return null;
        return PremiumDto.builder()
                .id(e.getId()),
                .policyId(e.getPolicyId())
                .amount(e.getAmount())
                .dueDate(e.getDueDate())
                .paidDate(e.getPaidDate())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .paymentMethod(e.getPaymentMethod())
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
