package com.domainverse.service.impl;

import com.domainverse.dto.NotificationDto;
import com.domainverse.dto.PageResponse;
import com.domainverse.entity.Notification;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.NotificationRepository;
import com.domainverse.service.NotificationService;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository repository;

    public NotificationServiceImpl(NotificationRepository repository) {
        this.repository = repository;
    }

    @Override @Transactional(readOnly = true)
    public PageResponse<NotificationDto> getUserNotifications(Long userId, Pageable pageable) {
        return PageResponse.from(repository.findByUserIdOrderByCreatedAtDesc(userId, pageable).map(NotificationDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public PageResponse<NotificationDto> getUnread(Long userId, Pageable pageable) {
        return PageResponse.from(repository.findByUserIdAndIsReadFalseOrderByCreatedAtDesc(userId, pageable).map(NotificationDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public long countUnread(Long userId) {
        return repository.countByUserIdAndIsReadFalse(userId);
    }

    @Override @Transactional
    public NotificationDto create(NotificationDto dto) {
        Notification n = Notification.builder()
                .userId(dto.getUserId()).title(dto.getTitle()).message(dto.getMessage())
                .type(dto.getType() != null ? Notification.NotificationType.valueOf(dto.getType()) : Notification.NotificationType.INFO)
                .isRead(false).link(dto.getLink()).domainCode(dto.getDomainCode()).build();
        n.setIsActive(true);
        return NotificationDto.fromEntity(repository.save(n));
    }

    @Override @Transactional
    public void markAsRead(Long id) {
        Notification n = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Notification", "id", id));
        n.setIsRead(true);
        repository.save(n);
    }

    @Override @Transactional
    public void markAllAsRead(Long userId) {
        repository.findByUserIdAndIsReadFalseOrderByCreatedAtDesc(userId, Pageable.unpaged())
                .forEach(n -> { n.setIsRead(true); repository.save(n); });
    }

    @Override @Transactional
    public void delete(Long id) {
        Notification n = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Notification", "id", id));
        n.setIsActive(false);
        repository.save(n);
    }
}
