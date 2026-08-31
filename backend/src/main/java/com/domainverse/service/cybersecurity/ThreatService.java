package com.domainverse.service.cybersecurity;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.ThreatDto;
import org.springframework.data.domain.Pageable;

public interface ThreatService {

    PageResponse<ThreatDto> getAll(Pageable pageable);

    ThreatDto getById(Long id);

    ThreatDto create(ThreatDto request);

    ThreatDto update(Long id, ThreatDto request);

    void delete(Long id);

    long countActive();
    java.util.List<ThreatDto> listActive();
    ThreatDto activate(Long id);
    ThreatDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<ThreatDto> createBulk(java.util.List<ThreatDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
