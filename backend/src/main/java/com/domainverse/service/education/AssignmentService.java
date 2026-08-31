package com.domainverse.service.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.AssignmentDto;
import org.springframework.data.domain.Pageable;

public interface AssignmentService {

    PageResponse<AssignmentDto> getAll(Pageable pageable);

    AssignmentDto getById(Long id);

    AssignmentDto create(AssignmentDto request);

    AssignmentDto update(Long id, AssignmentDto request);

    void delete(Long id);

    long countActive();
    java.util.List<AssignmentDto> listActive();
    AssignmentDto activate(Long id);
    AssignmentDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<AssignmentDto> createBulk(java.util.List<AssignmentDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
