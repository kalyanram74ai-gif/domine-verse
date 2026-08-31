package com.domainverse.mapper.embedded;

import com.domainverse.dto.embedded.EmbeddedDeviceDto;
import com.domainverse.dto.embedded.EmbeddedDeviceCreateRequest;
import com.domainverse.dto.embedded.EmbeddedDeviceUpdateRequest;
import com.domainverse.entity.embedded.EmbeddedDevice;
import org.springframework.stereotype.Component;

@Component
public class EmbeddedDeviceMapper {

    public EmbeddedDeviceDto toDto(EmbeddedDevice entity) {
        return EmbeddedDeviceDto.fromEntity(entity);
    }

    public EmbeddedDevice toEntity(EmbeddedDeviceCreateRequest request) {
        if (request == null) return null;
        EmbeddedDevice entity = EmbeddedDevice.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(EmbeddedDeviceCreateRequest request, EmbeddedDevice entity) {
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

    public void applyUpdate(EmbeddedDeviceUpdateRequest request, EmbeddedDevice entity) {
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

    public EmbeddedDeviceDto toDtoSafe(EmbeddedDevice entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
