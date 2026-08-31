package com.domainverse.dto.networking;

import com.domainverse.entity.networking.NetworkLog;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NetworkLogDto {

    private Long id;
    private Long deviceId;
    private String logLevel;
    private String eventType;
    private String message;
    private String sourceIp;
    private String destinationIp;
    private String protocol;
    private Integer port;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static NetworkLogDto fromEntity(NetworkLog e) {
        if (e == null) return null;
        return NetworkLogDto.builder()
                .id(e.getId())
                .deviceId(e.getDeviceId())
                .logLevel(e.getLogLevel())
                .eventType(e.getEventType())
                .message(e.getMessage())
                .sourceIp(e.getSourceIp())
                .destinationIp(e.getDestinationIp())
                .protocol(e.getProtocol())
                .port(e.getPort())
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
