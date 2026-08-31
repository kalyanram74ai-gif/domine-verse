package com.domainverse.dto.cybersecurity;

import com.domainverse.entity.cybersecurity.SecurityAlert;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecurityAlertDto {

    private Long id;
    private String alertCode;
    private String title;
    private String message;
    private String severity;
    private String source;
    private String status;
    private LocalDateTime triggeredAt;
    private LocalDateTime acknowledgedAt;
    private Long acknowledgedBy;
    private Long relatedIncidentId;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static SecurityAlertDto fromEntity(SecurityAlert e) {
        if (e == null) return null;
        return SecurityAlertDto.builder()
                .id(e.getId())
                .alertCode(e.getAlertCode())
                .title(e.getTitle())
                .message(e.getMessage())
                .severity(e.getSeverity() != null ? e.getSeverity().name() : null)
                .source(e.getSource())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .triggeredAt(e.getTriggeredAt())
                .acknowledgedAt(e.getAcknowledgedAt())
                .acknowledgedBy(e.getAcknowledgedBy())
                .relatedIncidentId(e.getRelatedIncidentId())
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
