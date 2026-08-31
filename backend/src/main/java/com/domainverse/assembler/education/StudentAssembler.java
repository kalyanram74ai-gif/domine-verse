package com.domainverse.assembler.education;

import com.domainverse.dto.education.StudentDto;
import com.domainverse.entity.education.Student;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class StudentAssembler {

    public StudentDto toModel(Student entity) {
        return StudentDto.fromEntity(entity);
    }

    public List<StudentDto> toModelList(List<Student> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<StudentDto> toModelList(Page<Student> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public StudentDto toModelSafe(Student entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Student> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
