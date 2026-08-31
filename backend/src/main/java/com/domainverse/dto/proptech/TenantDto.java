package com.domainverse.dto.proptech;

import com.domainverse.entity.proptech.Tenant;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TenantDto {

    private Long id;
    private String tenantCode;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Long propertyId;
    private LocalDate leaseStart;
    private LocalDate leaseEnd;
    private BigDecimal rentAmount;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static TenantDto fromEntity(Tenant e) {
        if (e == null) return null;
        return TenantDto.builder()
                .id(e.getId()),
                .tenantCode(e.getTenantCode())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .email(e.getEmail())
                .phone(e.getPhone())
                .propertyId(e.getPropertyId())
                .leaseStart(e.getLeaseStart())
                .leaseEnd(e.getLeaseEnd())
                .rentAmount(e.getRentAmount())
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
