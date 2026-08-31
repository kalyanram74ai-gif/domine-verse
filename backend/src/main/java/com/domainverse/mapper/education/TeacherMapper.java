package com.domainverse.mapper.education;

import com.domainverse.dto.education.TeacherDto;
import com.domainverse.dto.education.TeacherCreateRequest;
import com.domainverse.dto.education.TeacherUpdateRequest;
import com.domainverse.entity.education.Teacher;
import org.springframework.stereotype.Component;

@Component
public class TeacherMapper {

    public TeacherDto toDto(Teacher entity) {
        return TeacherDto.fromEntity(entity);
    }

    public Teacher toEntity(TeacherCreateRequest request) {
        if (request == null) return null;
        Teacher entity = Teacher.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(TeacherCreateRequest request, Teacher entity) {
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

    public void applyUpdate(TeacherUpdateRequest request, Teacher entity) {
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

    public TeacherDto toDtoSafe(Teacher entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
