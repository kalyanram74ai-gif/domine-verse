package com.domainverse.dto.networking;

import com.domainverse.entity.networking.NetworkDevice;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NetworkDeviceDto {

    private Long id;
    private String deviceCode;
    private String hostname;
    private String deviceType;
    private String ipAddress;
    private String macAddress;
    private String manufacturer;
    private String model;
    private String firmwareVersion;
    private String location;
    private String status;
    private LocalDateTime lastSeenAt;
    private Long uptimeSeconds;
    private Double cpuUsage;
    private Double memoryUsage;
    private String notes;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static NetworkDeviceDto fromEntity(NetworkDevice e) {
        if (e == null) return null;
        return NetworkDeviceDto.builder()
                .id(e.getId())
                .deviceCode(e.getDeviceCode())
                .hostname(e.getHostname())
                .deviceType(e.getDeviceType() != null ? e.getDeviceType().name() : null)
                .ipAddress(e.getIpAddress())
                .macAddress(e.getMacAddress())
                .manufacturer(e.getManufacturer())
                .model(e.getModel())
                .firmwareVersion(e.getFirmwareVersion())
                .location(e.getLocation())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .lastSeenAt(e.getLastSeenAt())
                .uptimeSeconds(e.getUptimeSeconds())
                .cpuUsage(e.getCpuUsage())
                .memoryUsage(e.getMemoryUsage())
                .notes(e.getNotes())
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
