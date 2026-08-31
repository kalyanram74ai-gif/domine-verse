package com.domainverse.service.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.LegalTaskDto;
import org.springframework.data.domain.Pageable;

public interface LegalTaskService {
    PageResponse<LegalTaskDto> getAll(Pageable pageable);
    LegalTaskDto getById(Long id);
    LegalTaskDto create(LegalTaskDto request);
    LegalTaskDto update(Long id, LegalTaskDto request);
    void delete(Long id);

    long countActive();
    java.util.List<LegalTaskDto> listActive();
    LegalTaskDto activate(Long id);
    LegalTaskDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<LegalTaskDto> createBulk(java.util.List<LegalTaskDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
