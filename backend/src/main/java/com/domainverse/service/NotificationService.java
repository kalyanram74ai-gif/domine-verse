package com.domainverse.service;

import com.domainverse.dto.NotificationDto;
import com.domainverse.dto.PageResponse;
import org.springframework.data.domain.Pageable;

public interface NotificationService {
    PageResponse<NotificationDto> getUserNotifications(Long userId, Pageable pageable);
    PageResponse<NotificationDto> getUnread(Long userId, Pageable pageable);
    long countUnread(Long userId);
    NotificationDto create(NotificationDto dto);
    void markAsRead(Long id);
    void markAllAsRead(Long userId);
    void delete(Long id);
}
