package com.domainverse.dto.networking;

import com.domainverse.entity.networking.NetworkPerformance;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NetworkPerformanceDto {

    private Long id;
    private Long deviceId;
    private String metricType;
    private Double value;
    private String unit;
    private LocalDateTime recordedAt;
    private Double minValue;
    private Double maxValue;
    private Double avgValue;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static NetworkPerformanceDto fromEntity(NetworkPerformance e) {
        if (e == null) return null;
        return NetworkPerformanceDto.builder()
                .id(e.getId())
                .deviceId(e.getDeviceId())
                .metricType(e.getMetricType())
                .value(e.getValue())
                .unit(e.getUnit())
                .recordedAt(e.getRecordedAt())
                .minValue(e.getMinValue())
                .maxValue(e.getMaxValue())
                .avgValue(e.getAvgValue())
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
