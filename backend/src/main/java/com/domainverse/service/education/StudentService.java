package com.domainverse.service.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.StudentDto;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    PageResponse<StudentDto> getAll(Pageable pageable);

    StudentDto getById(Long id);

    StudentDto create(StudentDto request);

    StudentDto update(Long id, StudentDto request);

    void delete(Long id);

    long countActive();
    java.util.List<StudentDto> listActive();
    StudentDto activate(Long id);
    StudentDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<StudentDto> createBulk(java.util.List<StudentDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
