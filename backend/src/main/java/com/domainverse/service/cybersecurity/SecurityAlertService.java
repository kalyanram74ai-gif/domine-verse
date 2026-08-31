package com.domainverse.service.cybersecurity;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.SecurityAlertDto;
import org.springframework.data.domain.Pageable;

public interface SecurityAlertService {

    PageResponse<SecurityAlertDto> getAll(Pageable pageable);

    SecurityAlertDto getById(Long id);

    SecurityAlertDto create(SecurityAlertDto request);

    SecurityAlertDto update(Long id, SecurityAlertDto request);

    void delete(Long id);

    long countActive();
    java.util.List<SecurityAlertDto> listActive();
    SecurityAlertDto activate(Long id);
    SecurityAlertDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<SecurityAlertDto> createBulk(java.util.List<SecurityAlertDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
