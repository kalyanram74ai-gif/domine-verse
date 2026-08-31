package com.domainverse.mapper.proptech;

import com.domainverse.dto.proptech.TenantDto;
import com.domainverse.dto.proptech.TenantCreateRequest;
import com.domainverse.dto.proptech.TenantUpdateRequest;
import com.domainverse.entity.proptech.Tenant;
import org.springframework.stereotype.Component;

@Component
public class TenantMapper {

    public TenantDto toDto(Tenant entity) {
        return TenantDto.fromEntity(entity);
    }

    public Tenant toEntity(TenantCreateRequest request) {
        if (request == null) return null;
        Tenant entity = Tenant.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(TenantCreateRequest request, Tenant entity) {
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

    public void applyUpdate(TenantUpdateRequest request, Tenant entity) {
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

    public TenantDto toDtoSafe(Tenant entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
