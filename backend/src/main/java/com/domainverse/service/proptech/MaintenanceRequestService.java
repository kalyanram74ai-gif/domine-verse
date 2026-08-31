package com.domainverse.service.proptech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.proptech.MaintenanceRequestDto;
import org.springframework.data.domain.Pageable;

public interface MaintenanceRequestService {
    PageResponse<MaintenanceRequestDto> getAll(Pageable pageable);
    MaintenanceRequestDto getById(Long id);
    MaintenanceRequestDto create(MaintenanceRequestDto request);
    MaintenanceRequestDto update(Long id, MaintenanceRequestDto request);
    void delete(Long id);

    long countActive();
    java.util.List<MaintenanceRequestDto> listActive();
    MaintenanceRequestDto activate(Long id);
    MaintenanceRequestDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<MaintenanceRequestDto> createBulk(java.util.List<MaintenanceRequestDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
