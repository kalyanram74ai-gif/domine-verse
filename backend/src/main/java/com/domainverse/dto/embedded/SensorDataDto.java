package com.domainverse.dto.embedded;

import com.domainverse.entity.embedded.SensorData;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SensorDataDto {

    private Long id;
    private Long deviceId;
    private String sensorType;
    private Double value;
    private String unit;
    private LocalDateTime recordedAt;
    private String quality;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static SensorDataDto fromEntity(SensorData e) {
        if (e == null) return null;
        return SensorDataDto.builder()
                .id(e.getId()),
                .deviceId(e.getDeviceId())
                .sensorType(e.getSensorType())
                .value(e.getValue())
                .unit(e.getUnit())
                .recordedAt(e.getRecordedAt())
                .quality(e.getQuality())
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
