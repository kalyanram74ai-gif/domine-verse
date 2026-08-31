package com.domainverse.dto.cybersecurity;

import com.domainverse.entity.cybersecurity.SecurityLog;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecurityLogDto {

    private Long id;
    private String logLevel;
    private String eventType;
    private String sourceIp;
    private Long userId;
    private String username;
    private String action;
    private String resource;
    private String outcome;
    private String details;
    private String userAgent;
    private String sessionId;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static SecurityLogDto fromEntity(SecurityLog e) {
        if (e == null) return null;
        return SecurityLogDto.builder()
                .id(e.getId())
                .logLevel(e.getLogLevel())
                .eventType(e.getEventType())
                .sourceIp(e.getSourceIp())
                .userId(e.getUserId())
                .username(e.getUsername())
                .action(e.getAction())
                .resource(e.getResource())
                .outcome(e.getOutcome())
                .details(e.getDetails())
                .userAgent(e.getUserAgent())
                .sessionId(e.getSessionId())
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
