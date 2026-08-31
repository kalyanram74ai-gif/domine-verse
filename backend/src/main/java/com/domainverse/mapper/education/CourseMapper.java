package com.domainverse.mapper.education;

import com.domainverse.dto.education.CourseDto;
import com.domainverse.dto.education.CourseCreateRequest;
import com.domainverse.dto.education.CourseUpdateRequest;
import com.domainverse.entity.education.Course;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public CourseDto toDto(Course entity) {
        return CourseDto.fromEntity(entity);
    }

    public Course toEntity(CourseCreateRequest request) {
        if (request == null) return null;
        Course entity = Course.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(CourseCreateRequest request, Course entity) {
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

    public void applyUpdate(CourseUpdateRequest request, Course entity) {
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

    public CourseDto toDtoSafe(Course entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
