package com.domainverse.service.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.LegalClientDto;
import org.springframework.data.domain.Pageable;

public interface LegalClientService {
    PageResponse<LegalClientDto> getAll(Pageable pageable);
    LegalClientDto getById(Long id);
    LegalClientDto create(LegalClientDto request);
    LegalClientDto update(Long id, LegalClientDto request);
    void delete(Long id);

    long countActive();
    java.util.List<LegalClientDto> listActive();
    LegalClientDto activate(Long id);
    LegalClientDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<LegalClientDto> createBulk(java.util.List<LegalClientDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
