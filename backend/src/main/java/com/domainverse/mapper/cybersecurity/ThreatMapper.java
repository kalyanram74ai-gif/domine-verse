package com.domainverse.mapper.cybersecurity;

import com.domainverse.dto.cybersecurity.ThreatDto;
import com.domainverse.dto.cybersecurity.ThreatCreateRequest;
import com.domainverse.dto.cybersecurity.ThreatUpdateRequest;
import com.domainverse.entity.cybersecurity.Threat;
import org.springframework.stereotype.Component;

@Component
public class ThreatMapper {

    public ThreatDto toDto(Threat entity) {
        return ThreatDto.fromEntity(entity);
    }

    public Threat toEntity(ThreatCreateRequest request) {
        if (request == null) return null;
        Threat entity = Threat.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(ThreatCreateRequest request, Threat entity) {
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

    public void applyUpdate(ThreatUpdateRequest request, Threat entity) {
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

    public ThreatDto toDtoSafe(Threat entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
