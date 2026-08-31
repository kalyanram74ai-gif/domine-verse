package com.domainverse.mapper.agriculture;

import com.domainverse.dto.agriculture.FarmDto;
import com.domainverse.dto.agriculture.FarmCreateRequest;
import com.domainverse.dto.agriculture.FarmUpdateRequest;
import com.domainverse.entity.agriculture.Farm;
import org.springframework.stereotype.Component;

@Component
public class FarmMapper {

    public FarmDto toDto(Farm entity) {
        return FarmDto.fromEntity(entity);
    }

    public Farm toEntity(FarmCreateRequest request) {
        if (request == null) return null;
        Farm entity = Farm.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(FarmCreateRequest request, Farm entity) {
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

    public void applyUpdate(FarmUpdateRequest request, Farm entity) {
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

    public FarmDto toDtoSafe(Farm entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
