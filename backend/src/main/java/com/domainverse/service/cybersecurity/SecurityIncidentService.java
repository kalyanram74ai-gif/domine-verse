package com.domainverse.service.cybersecurity;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.SecurityIncidentDto;
import org.springframework.data.domain.Pageable;

public interface SecurityIncidentService {

    PageResponse<SecurityIncidentDto> getAll(Pageable pageable);

    SecurityIncidentDto getById(Long id);

    SecurityIncidentDto create(SecurityIncidentDto request);

    SecurityIncidentDto update(Long id, SecurityIncidentDto request);

    void delete(Long id);

    long countActive();
    java.util.List<SecurityIncidentDto> listActive();
    SecurityIncidentDto activate(Long id);
    SecurityIncidentDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<SecurityIncidentDto> createBulk(java.util.List<SecurityIncidentDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
