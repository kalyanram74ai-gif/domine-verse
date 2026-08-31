package com.domainverse.service.embedded;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.embedded.FirmwareDto;
import org.springframework.data.domain.Pageable;

public interface FirmwareService {
    PageResponse<FirmwareDto> getAll(Pageable pageable);
    FirmwareDto getById(Long id);
    FirmwareDto create(FirmwareDto request);
    FirmwareDto update(Long id, FirmwareDto request);
    void delete(Long id);

    long countActive();
    java.util.List<FirmwareDto> listActive();
    FirmwareDto activate(Long id);
    FirmwareDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<FirmwareDto> createBulk(java.util.List<FirmwareDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
