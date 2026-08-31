package com.domainverse.entity.cybersecurity;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cybersecurity_securitylogs", indexes = {
        @Index(name = "idx_cybersecurity_securitylog_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecurityLog extends BaseEntity {

    @Column(name = "log_level", length = 20)
    private String logLevel;

    @Column(name = "event_type", length = 50)
    private String eventType;

    @Column(name = "source_ip", length = 45)
    private String sourceIp;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "username", length = 50)
    private String username;

    @Column(name = "action", length = 100)
    private String action;

    @Column(name = "resource", length = 150)
    private String resource;

    @Column(name = "outcome", length = 30)
    private String outcome;

    @Column(name = "details", columnDefinition = "TEXT")
    private String details;

    @Column(name = "user_agent", length = 500)
    private String userAgent;

    @Column(name = "session_id", length = 100)
    private String sessionId;

}