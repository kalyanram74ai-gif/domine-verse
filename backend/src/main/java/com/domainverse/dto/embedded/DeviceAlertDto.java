package com.domainverse.dto.embedded;

import com.domainverse.entity.embedded.DeviceAlert;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceAlertDto {

    private Long id;
    private Long deviceId;
    private String alertType;
    private String message;
    private String severity;
    private String status;
    private LocalDateTime triggeredAt;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static DeviceAlertDto fromEntity(DeviceAlert e) {
        if (e == null) return null;
        return DeviceAlertDto.builder()
                .id(e.getId()),
                .deviceId(e.getDeviceId())
                .alertType(e.getAlertType())
                .message(e.getMessage())
                .severity(e.getSeverity() != null ? e.getSeverity().name() : null)
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .triggeredAt(e.getTriggeredAt())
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
