package com.domainverse.dto.embedded;

import com.domainverse.entity.embedded.DeviceConfig;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceConfigDto {

    private Long id;
    private Long deviceId;
    private String configKey;
    private String configValue;
    private LocalDateTime updatedAt;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static DeviceConfigDto fromEntity(DeviceConfig e) {
        if (e == null) return null;
        return DeviceConfigDto.builder()
                .id(e.getId()),
                .deviceId(e.getDeviceId())
                .configKey(e.getConfigKey())
                .configValue(e.getConfigValue())
                .updatedAt(e.getUpdatedAt())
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
