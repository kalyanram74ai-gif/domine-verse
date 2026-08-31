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
}
