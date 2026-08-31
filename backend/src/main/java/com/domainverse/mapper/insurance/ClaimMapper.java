package com.domainverse.mapper.insurance;

import com.domainverse.dto.insurance.ClaimDto;
import com.domainverse.dto.insurance.ClaimCreateRequest;
import com.domainverse.dto.insurance.ClaimUpdateRequest;
import com.domainverse.entity.insurance.Claim;
import org.springframework.stereotype.Component;

@Component
public class ClaimMapper {

    public ClaimDto toDto(Claim entity) {
        return ClaimDto.fromEntity(entity);
    }

    public Claim toEntity(ClaimCreateRequest request) {
        if (request == null) return null;
        Claim entity = Claim.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(ClaimCreateRequest request, Claim entity) {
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

    public void applyUpdate(ClaimUpdateRequest request, Claim entity) {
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

    public ClaimDto toDtoSafe(Claim entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
