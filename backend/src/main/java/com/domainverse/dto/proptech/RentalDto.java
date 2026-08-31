package com.domainverse.dto.proptech;

import com.domainverse.entity.proptech.Rental;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RentalDto {

    private Long id;
    private Long propertyId;
    private Long tenantId;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal monthlyRent;
    private BigDecimal deposit;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static RentalDto fromEntity(Rental e) {
        if (e == null) return null;
        return RentalDto.builder()
                .id(e.getId()),
                .propertyId(e.getPropertyId())
                .tenantId(e.getTenantId())
                .startDate(e.getStartDate())
                .endDate(e.getEndDate())
                .monthlyRent(e.getMonthlyRent())
                .deposit(e.getDeposit())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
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
