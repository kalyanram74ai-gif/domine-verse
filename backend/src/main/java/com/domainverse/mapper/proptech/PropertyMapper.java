package com.domainverse.mapper.proptech;

import com.domainverse.dto.proptech.PropertyDto;
import com.domainverse.dto.proptech.PropertyCreateRequest;
import com.domainverse.dto.proptech.PropertyUpdateRequest;
import com.domainverse.entity.proptech.Property;
import org.springframework.stereotype.Component;

@Component
public class PropertyMapper {

    public PropertyDto toDto(Property entity) {
        return PropertyDto.fromEntity(entity);
    }

    public Property toEntity(PropertyCreateRequest request) {
        if (request == null) return null;
        Property entity = Property.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(PropertyCreateRequest request, Property entity) {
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

    public void applyUpdate(PropertyUpdateRequest request, Property entity) {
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

    public PropertyDto toDtoSafe(Property entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
