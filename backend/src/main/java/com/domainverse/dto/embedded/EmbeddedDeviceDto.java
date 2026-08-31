package com.domainverse.dto.embedded;

import com.domainverse.entity.embedded.EmbeddedDevice;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmbeddedDeviceDto {

    private Long id;
    private String deviceCode;
    private String name;
    private String deviceType;
    private String serialNumber;
    private String firmwareVersion;
    private String status;
    private String location;
    private LocalDateTime lastSeenAt;
    private String ipAddress;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static EmbeddedDeviceDto fromEntity(EmbeddedDevice e) {
        if (e == null) return null;
        return EmbeddedDeviceDto.builder()
                .id(e.getId()),
                .deviceCode(e.getDeviceCode())
                .name(e.getName())
                .deviceType(e.getDeviceType())
                .serialNumber(e.getSerialNumber())
                .firmwareVersion(e.getFirmwareVersion())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .location(e.getLocation())
                .lastSeenAt(e.getLastSeenAt())
                .ipAddress(e.getIpAddress())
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
