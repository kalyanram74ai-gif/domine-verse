package com.domainverse.service.impl;

import com.domainverse.dto.PageResponse;
import com.domainverse.entity.AuditLog;
import com.domainverse.repository.AuditLogRepository;
import com.domainverse.service.AuditLogService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository auditLogRepository;

    public AuditLogServiceImpl(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Override
    @Transactional
    public void log(Long userId, String username, String action, String resourceType,
                    Long resourceId, String details, String ipAddress, String userAgent) {
        AuditLog log = AuditLog.builder()
                .userId(userId)
                .username(username)
                .action(action)
                .resourceType(resourceType)
                .resourceId(resourceId)
                .details(details)
                .ipAddress(ipAddress)
                .userAgent(userAgent)
                .status(AuditLog.AuditStatus.SUCCESS)
                .build();
        log.setIsActive(true);
        auditLogRepository.save(log);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<AuditLog> getAuditLogs(String search, Pageable pageable) {
        Page<AuditLog> page = auditLogRepository.search(search, pageable);
        return PageResponse.from(page);
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<AuditLogDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(AuditLogDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public AuditLogDto activate(Long id) {
        AuditLog entity = find(id);
        entity.setIsActive(true);
        return AuditLogDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public AuditLogDto deactivate(Long id) {
        AuditLog entity = find(id);
        entity.setIsActive(false);
        return AuditLogDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<AuditLogDto> createBulk(java.util.List<AuditLogDto> requests) {
        java.util.List<AuditLogDto> results = new java.util.ArrayList<>();
        for (AuditLogDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<AuditLogDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(AuditLogDto::fromEntity);
    }

    @Transactional
    public void softDeleteAll(java.util.List<Long> ids) {
        for (Long id : ids) {
            repository.findById(id).ifPresent(e -> {
                e.setIsActive(false);
                repository.save(e);
            });
        }
    }

}
