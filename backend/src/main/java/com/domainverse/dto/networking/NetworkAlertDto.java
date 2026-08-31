package com.domainverse.dto.networking;

import com.domainverse.entity.networking.NetworkAlert;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NetworkAlertDto {

    private Long id;
    private String alertCode;
    private Long deviceId;
    private String title;
    private String message;
    private String severity;
    private String status;
    private String metricName;
    private Double metricValue;
    private Double threshold;
    private LocalDateTime triggeredAt;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static NetworkAlertDto fromEntity(NetworkAlert e) {
        if (e == null) return null;
        return NetworkAlertDto.builder()
                .id(e.getId())
                .alertCode(e.getAlertCode())
                .deviceId(e.getDeviceId())
                .title(e.getTitle())
                .message(e.getMessage())
                .severity(e.getSeverity() != null ? e.getSeverity().name() : null)
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .metricName(e.getMetricName())
                .metricValue(e.getMetricValue())
                .threshold(e.getThreshold())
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
