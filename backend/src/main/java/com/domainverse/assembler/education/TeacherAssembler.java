package com.domainverse.assembler.education;

import com.domainverse.dto.education.TeacherDto;
import com.domainverse.entity.education.Teacher;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class TeacherAssembler {

    public TeacherDto toModel(Teacher entity) {
        return TeacherDto.fromEntity(entity);
    }

    public List<TeacherDto> toModelList(List<Teacher> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<TeacherDto> toModelList(Page<Teacher> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public TeacherDto toModelSafe(Teacher entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Teacher> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
