package com.domainverse.mapper.logistics;

import com.domainverse.dto.logistics.VehicleDto;
import com.domainverse.dto.logistics.VehicleCreateRequest;
import com.domainverse.dto.logistics.VehicleUpdateRequest;
import com.domainverse.entity.logistics.Vehicle;
import org.springframework.stereotype.Component;

@Component
public class VehicleMapper {

    public VehicleDto toDto(Vehicle entity) {
        return VehicleDto.fromEntity(entity);
    }

    public Vehicle toEntity(VehicleCreateRequest request) {
        if (request == null) return null;
        Vehicle entity = Vehicle.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(VehicleCreateRequest request, Vehicle entity) {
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

    public void applyUpdate(VehicleUpdateRequest request, Vehicle entity) {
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

    public VehicleDto toDtoSafe(Vehicle entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
