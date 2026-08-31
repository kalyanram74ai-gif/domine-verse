package com.domainverse.mapper.healthcare;

import com.domainverse.dto.healthcare.DoctorDto;
import com.domainverse.dto.healthcare.DoctorCreateRequest;
import com.domainverse.dto.healthcare.DoctorUpdateRequest;
import com.domainverse.entity.healthcare.Doctor;
import org.springframework.stereotype.Component;

@Component
public class DoctorMapper {

    public DoctorDto toDto(Doctor entity) {
        return DoctorDto.fromEntity(entity);
    }

    public Doctor toEntity(DoctorCreateRequest request) {
        if (request == null) return null;
        Doctor entity = Doctor.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(DoctorCreateRequest request, Doctor entity) {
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

    public void applyUpdate(DoctorUpdateRequest request, Doctor entity) {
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

    public DoctorDto toDtoSafe(Doctor entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
