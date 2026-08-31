package com.domainverse.mapper.education;

import com.domainverse.dto.education.StudentDto;
import com.domainverse.dto.education.StudentCreateRequest;
import com.domainverse.dto.education.StudentUpdateRequest;
import com.domainverse.entity.education.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public StudentDto toDto(Student entity) {
        return StudentDto.fromEntity(entity);
    }

    public Student toEntity(StudentCreateRequest request) {
        if (request == null) return null;
        Student entity = Student.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(StudentCreateRequest request, Student entity) {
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

    public void applyUpdate(StudentUpdateRequest request, Student entity) {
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

    public StudentDto toDtoSafe(Student entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
