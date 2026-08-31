package com.domainverse.service.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.TeacherDto;
import org.springframework.data.domain.Pageable;

public interface TeacherService {

    PageResponse<TeacherDto> getAll(Pageable pageable);

    TeacherDto getById(Long id);

    TeacherDto create(TeacherDto request);

    TeacherDto update(Long id, TeacherDto request);

    void delete(Long id);

    long countActive();
    java.util.List<TeacherDto> listActive();
    TeacherDto activate(Long id);
    TeacherDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<TeacherDto> createBulk(java.util.List<TeacherDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
