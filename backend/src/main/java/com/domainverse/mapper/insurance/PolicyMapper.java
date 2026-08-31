package com.domainverse.mapper.insurance;

import com.domainverse.dto.insurance.PolicyDto;
import com.domainverse.dto.insurance.PolicyCreateRequest;
import com.domainverse.dto.insurance.PolicyUpdateRequest;
import com.domainverse.entity.insurance.Policy;
import org.springframework.stereotype.Component;

@Component
public class PolicyMapper {

    public PolicyDto toDto(Policy entity) {
        return PolicyDto.fromEntity(entity);
    }

    public Policy toEntity(PolicyCreateRequest request) {
        if (request == null) return null;
        Policy entity = Policy.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(PolicyCreateRequest request, Policy entity) {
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

    public void applyUpdate(PolicyUpdateRequest request, Policy entity) {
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

    public PolicyDto toDtoSafe(Policy entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
