package com.domainverse.mapper.legal;

import com.domainverse.dto.legal.LegalCaseDto;
import com.domainverse.dto.legal.LegalCaseCreateRequest;
import com.domainverse.dto.legal.LegalCaseUpdateRequest;
import com.domainverse.entity.legal.LegalCase;
import org.springframework.stereotype.Component;

@Component
public class LegalCaseMapper {

    public LegalCaseDto toDto(LegalCase entity) {
        return LegalCaseDto.fromEntity(entity);
    }

    public LegalCase toEntity(LegalCaseCreateRequest request) {
        if (request == null) return null;
        LegalCase entity = LegalCase.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(LegalCaseCreateRequest request, LegalCase entity) {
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

    public void applyUpdate(LegalCaseUpdateRequest request, LegalCase entity) {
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

    public LegalCaseDto toDtoSafe(LegalCase entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
