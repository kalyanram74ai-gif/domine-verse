package com.domainverse.service.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.CourseDto;
import org.springframework.data.domain.Pageable;

public interface CourseService {

    PageResponse<CourseDto> getAll(Pageable pageable);

    CourseDto getById(Long id);

    CourseDto create(CourseDto request);

    CourseDto update(Long id, CourseDto request);

    void delete(Long id);

    long countActive();
    java.util.List<CourseDto> listActive();
    CourseDto activate(Long id);
    CourseDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<CourseDto> createBulk(java.util.List<CourseDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
