package com.domainverse.service.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.DepartmentDto;
import org.springframework.data.domain.Pageable;

public interface DepartmentService {

    PageResponse<DepartmentDto> getAll(Pageable pageable);

    DepartmentDto getById(Long id);

    DepartmentDto create(DepartmentDto request);

    DepartmentDto update(Long id, DepartmentDto request);

    void delete(Long id);

    long countActive();
    java.util.List<DepartmentDto> listActive();
    DepartmentDto activate(Long id);
    DepartmentDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<DepartmentDto> createBulk(java.util.List<DepartmentDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
