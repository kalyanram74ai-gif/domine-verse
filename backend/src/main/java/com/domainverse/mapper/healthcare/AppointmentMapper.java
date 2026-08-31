package com.domainverse.mapper.healthcare;

import com.domainverse.dto.healthcare.AppointmentDto;
import com.domainverse.dto.healthcare.AppointmentCreateRequest;
import com.domainverse.dto.healthcare.AppointmentUpdateRequest;
import com.domainverse.entity.healthcare.Appointment;
import org.springframework.stereotype.Component;

@Component
public class AppointmentMapper {

    public AppointmentDto toDto(Appointment entity) {
        return AppointmentDto.fromEntity(entity);
    }

    public Appointment toEntity(AppointmentCreateRequest request) {
        if (request == null) return null;
        Appointment entity = Appointment.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(AppointmentCreateRequest request, Appointment entity) {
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

    public void applyUpdate(AppointmentUpdateRequest request, Appointment entity) {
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

    public AppointmentDto toDtoSafe(Appointment entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
