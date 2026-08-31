package com.domainverse.mapper.agriculture;

import com.domainverse.dto.agriculture.CropDto;
import com.domainverse.dto.agriculture.CropCreateRequest;
import com.domainverse.dto.agriculture.CropUpdateRequest;
import com.domainverse.entity.agriculture.Crop;
import org.springframework.stereotype.Component;

@Component
public class CropMapper {

    public CropDto toDto(Crop entity) {
        return CropDto.fromEntity(entity);
    }

    public Crop toEntity(CropCreateRequest request) {
        if (request == null) return null;
        Crop entity = Crop.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(CropCreateRequest request, Crop entity) {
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

    public void applyUpdate(CropUpdateRequest request, Crop entity) {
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

    public CropDto toDtoSafe(Crop entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
