package com.domainverse.service;

import com.domainverse.dto.PageResponse;
import com.domainverse.entity.AuditLog;
import org.springframework.data.domain.Pageable;

public interface AuditLogService {

    void log(Long userId, String username, String action, String resourceType,
             Long resourceId, String details, String ipAddress, String userAgent);

    PageResponse<AuditLog> getAuditLogs(String search, Pageable pageable);
}
