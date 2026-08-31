package com.domainverse.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "notifications", indexes = {
        @Index(name = "idx_notification_user", columnList = "user_id"),
        @Index(name = "idx_notification_read", columnList = "is_read")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification extends BaseEntity {

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", length = 30)
    private NotificationType type = NotificationType.INFO;

    @Column(name = "is_read")
    private Boolean isRead = false;

    @Column(name = "link", length = 500)
    private String link;

    @Column(name = "domain_code", length = 50)
    private String domainCode;

    public enum NotificationType {
        INFO, SUCCESS, WARNING, ERROR, ALERT
    }
}
