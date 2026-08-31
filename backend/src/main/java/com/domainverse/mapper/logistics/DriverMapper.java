package com.domainverse.mapper.logistics;

import com.domainverse.dto.logistics.DriverDto;
import com.domainverse.dto.logistics.DriverCreateRequest;
import com.domainverse.dto.logistics.DriverUpdateRequest;
import com.domainverse.entity.logistics.Driver;
import org.springframework.stereotype.Component;

@Component
public class DriverMapper {

    public DriverDto toDto(Driver entity) {
        return DriverDto.fromEntity(entity);
    }

    public Driver toEntity(DriverCreateRequest request) {
        if (request == null) return null;
        Driver entity = Driver.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(DriverCreateRequest request, Driver entity) {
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

    public void applyUpdate(DriverUpdateRequest request, Driver entity) {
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

    public DriverDto toDtoSafe(Driver entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
