package com.domainverse.mapper.healthcare;

import com.domainverse.dto.healthcare.PatientDto;
import com.domainverse.dto.healthcare.PatientCreateRequest;
import com.domainverse.dto.healthcare.PatientUpdateRequest;
import com.domainverse.entity.healthcare.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {

    public PatientDto toDto(Patient entity) {
        return PatientDto.fromEntity(entity);
    }

    public Patient toEntity(PatientCreateRequest request) {
        if (request == null) return null;
        Patient entity = Patient.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(PatientCreateRequest request, Patient entity) {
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

    public void applyUpdate(PatientUpdateRequest request, Patient entity) {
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

    public PatientDto toDtoSafe(Patient entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
