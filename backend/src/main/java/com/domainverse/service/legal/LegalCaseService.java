package com.domainverse.service.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.LegalCaseDto;
import org.springframework.data.domain.Pageable;

public interface LegalCaseService {
    PageResponse<LegalCaseDto> getAll(Pageable pageable);
    LegalCaseDto getById(Long id);
    LegalCaseDto create(LegalCaseDto request);
    LegalCaseDto update(Long id, LegalCaseDto request);
    void delete(Long id);

    long countActive();
    java.util.List<LegalCaseDto> listActive();
    LegalCaseDto activate(Long id);
    LegalCaseDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<LegalCaseDto> createBulk(java.util.List<LegalCaseDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
