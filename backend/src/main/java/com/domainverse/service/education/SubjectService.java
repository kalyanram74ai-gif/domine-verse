package com.domainverse.service.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.SubjectDto;
import org.springframework.data.domain.Pageable;

public interface SubjectService {

    PageResponse<SubjectDto> getAll(Pageable pageable);

    SubjectDto getById(Long id);

    SubjectDto create(SubjectDto request);

    SubjectDto update(Long id, SubjectDto request);

    void delete(Long id);

    long countActive();
    java.util.List<SubjectDto> listActive();
    SubjectDto activate(Long id);
    SubjectDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<SubjectDto> createBulk(java.util.List<SubjectDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
