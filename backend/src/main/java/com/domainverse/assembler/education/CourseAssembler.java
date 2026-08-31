package com.domainverse.assembler.education;

import com.domainverse.dto.education.CourseDto;
import com.domainverse.entity.education.Course;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CourseAssembler {

    public CourseDto toModel(Course entity) {
        return CourseDto.fromEntity(entity);
    }

    public List<CourseDto> toModelList(List<Course> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<CourseDto> toModelList(Page<Course> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public CourseDto toModelSafe(Course entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Course> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
