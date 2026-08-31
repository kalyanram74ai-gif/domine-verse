package com.domainverse.dto;

import com.domainverse.entity.Notification;
import lombok.*;
import java.time.LocalDateTime;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class NotificationDto {
    private Long id;
    private Long userId;
    private String title;
    private String message;
    private String type;
    private Boolean isRead;
    private String link;
    private String domainCode;
    private LocalDateTime createdAt;

    public static NotificationDto fromEntity(Notification n) {
        if (n == null) return null;
        return NotificationDto.builder()
                .id(n.getId()).userId(n.getUserId()).title(n.getTitle())
                .message(n.getMessage())
                .type(n.getType() != null ? n.getType().name() : null)
                .isRead(n.getIsRead()).link(n.getLink()).domainCode(n.getDomainCode())
                .createdAt(n.getCreatedAt()).build();
    }
}
