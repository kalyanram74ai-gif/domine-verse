package com.domainverse.service.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.ExamDto;
import org.springframework.data.domain.Pageable;

public interface ExamService {

    PageResponse<ExamDto> getAll(Pageable pageable);

    ExamDto getById(Long id);

    ExamDto create(ExamDto request);

    ExamDto update(Long id, ExamDto request);

    void delete(Long id);

    long countActive();
    java.util.List<ExamDto> listActive();
    ExamDto activate(Long id);
    ExamDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<ExamDto> createBulk(java.util.List<ExamDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
