package com.domainverse.service.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.CaseDocumentDto;
import org.springframework.data.domain.Pageable;

public interface CaseDocumentService {
    PageResponse<CaseDocumentDto> getAll(Pageable pageable);
    CaseDocumentDto getById(Long id);
    CaseDocumentDto create(CaseDocumentDto request);
    CaseDocumentDto update(Long id, CaseDocumentDto request);
    void delete(Long id);

    long countActive();
    java.util.List<CaseDocumentDto> listActive();
    CaseDocumentDto activate(Long id);
    CaseDocumentDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<CaseDocumentDto> createBulk(java.util.List<CaseDocumentDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
