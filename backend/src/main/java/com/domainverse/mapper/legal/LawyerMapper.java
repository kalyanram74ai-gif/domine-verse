package com.domainverse.mapper.legal;

import com.domainverse.dto.legal.LawyerDto;
import com.domainverse.dto.legal.LawyerCreateRequest;
import com.domainverse.dto.legal.LawyerUpdateRequest;
import com.domainverse.entity.legal.Lawyer;
import org.springframework.stereotype.Component;

@Component
public class LawyerMapper {

    public LawyerDto toDto(Lawyer entity) {
        return LawyerDto.fromEntity(entity);
    }

    public Lawyer toEntity(LawyerCreateRequest request) {
        if (request == null) return null;
        Lawyer entity = Lawyer.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(LawyerCreateRequest request, Lawyer entity) {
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

    public void applyUpdate(LawyerUpdateRequest request, Lawyer entity) {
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

    public LawyerDto toDtoSafe(Lawyer entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
