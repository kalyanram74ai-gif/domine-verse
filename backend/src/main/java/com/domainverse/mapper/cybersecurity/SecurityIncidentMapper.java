package com.domainverse.mapper.cybersecurity;

import com.domainverse.dto.cybersecurity.SecurityIncidentDto;
import com.domainverse.dto.cybersecurity.SecurityIncidentCreateRequest;
import com.domainverse.dto.cybersecurity.SecurityIncidentUpdateRequest;
import com.domainverse.entity.cybersecurity.SecurityIncident;
import org.springframework.stereotype.Component;

@Component
public class SecurityIncidentMapper {

    public SecurityIncidentDto toDto(SecurityIncident entity) {
        return SecurityIncidentDto.fromEntity(entity);
    }

    public SecurityIncident toEntity(SecurityIncidentCreateRequest request) {
        if (request == null) return null;
        SecurityIncident entity = SecurityIncident.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(SecurityIncidentCreateRequest request, SecurityIncident entity) {
        if (request == null || entity == null) return;
        // Field mapping applied in service layer via DTO conversion
        // Extended mapping hooks for domain-specific create logic
        if (request.getNotes() != null) {
            // notes handled per entity shape
        }
        if (request.getStatus() != null) {
            // status enum conversion in service
        }
    }

    public void applyUpdate(SecurityIncidentUpdateRequest request, SecurityIncident entity) {
        if (request == null || entity == null) return;
        if (request.getIsActive() != null) {
            entity.setIsActive(request.getIsActive());
        }
        if (request.getNotes() != null) {
            // notes
        }
        if (request.getStatus() != null) {
            // status
        }
    }

    public SecurityIncidentDto toDtoSafe(SecurityIncident entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
