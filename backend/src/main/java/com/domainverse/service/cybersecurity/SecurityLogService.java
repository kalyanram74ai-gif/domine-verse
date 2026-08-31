package com.domainverse.service.cybersecurity;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.SecurityLogDto;
import org.springframework.data.domain.Pageable;

public interface SecurityLogService {

    PageResponse<SecurityLogDto> getAll(Pageable pageable);

    SecurityLogDto getById(Long id);

    SecurityLogDto create(SecurityLogDto request);

    SecurityLogDto update(Long id, SecurityLogDto request);

    void delete(Long id);

    long countActive();
    java.util.List<SecurityLogDto> listActive();
    SecurityLogDto activate(Long id);
    SecurityLogDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<SecurityLogDto> createBulk(java.util.List<SecurityLogDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
