package com.domainverse.dto.proptech;

import com.domainverse.entity.proptech.MaintenanceRequest;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceRequestDto {

    private Long id;
    private Long propertyId;
    private Long tenantId;
    private String title;
    private String description;
    private String priority;
    private String status;
    private LocalDateTime requestedAt;
    private LocalDateTime completedAt;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static MaintenanceRequestDto fromEntity(MaintenanceRequest e) {
        if (e == null) return null;
        return MaintenanceRequestDto.builder()
                .id(e.getId()),
                .propertyId(e.getPropertyId())
                .tenantId(e.getTenantId())
                .title(e.getTitle())
                .description(e.getDescription())
                .priority(e.getPriority())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .requestedAt(e.getRequestedAt())
                .completedAt(e.getCompletedAt())
                .isActive(e.getIsActive())
                .createdAt(e.getCreatedAt())
                .build();
    }
}