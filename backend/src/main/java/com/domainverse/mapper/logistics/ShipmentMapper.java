package com.domainverse.mapper.logistics;

import com.domainverse.dto.logistics.ShipmentDto;
import com.domainverse.dto.logistics.ShipmentCreateRequest;
import com.domainverse.dto.logistics.ShipmentUpdateRequest;
import com.domainverse.entity.logistics.Shipment;
import org.springframework.stereotype.Component;

@Component
public class ShipmentMapper {

    public ShipmentDto toDto(Shipment entity) {
        return ShipmentDto.fromEntity(entity);
    }

    public Shipment toEntity(ShipmentCreateRequest request) {
        if (request == null) return null;
        Shipment entity = Shipment.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(ShipmentCreateRequest request, Shipment entity) {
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

    public void applyUpdate(ShipmentUpdateRequest request, Shipment entity) {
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

    public ShipmentDto toDtoSafe(Shipment entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
