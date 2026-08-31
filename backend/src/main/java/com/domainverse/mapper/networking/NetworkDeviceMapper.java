package com.domainverse.mapper.networking;

import com.domainverse.dto.networking.NetworkDeviceDto;
import com.domainverse.dto.networking.NetworkDeviceCreateRequest;
import com.domainverse.dto.networking.NetworkDeviceUpdateRequest;
import com.domainverse.entity.networking.NetworkDevice;
import org.springframework.stereotype.Component;

@Component
public class NetworkDeviceMapper {

    public NetworkDeviceDto toDto(NetworkDevice entity) {
        return NetworkDeviceDto.fromEntity(entity);
    }

    public NetworkDevice toEntity(NetworkDeviceCreateRequest request) {
        if (request == null) return null;
        NetworkDevice entity = NetworkDevice.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(NetworkDeviceCreateRequest request, NetworkDevice entity) {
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

    public void applyUpdate(NetworkDeviceUpdateRequest request, NetworkDevice entity) {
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

    public NetworkDeviceDto toDtoSafe(NetworkDevice entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
