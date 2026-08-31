package com.domainverse.service.embedded;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.embedded.DeviceAlertDto;
import org.springframework.data.domain.Pageable;

public interface DeviceAlertService {
    PageResponse<DeviceAlertDto> getAll(Pageable pageable);
    DeviceAlertDto getById(Long id);
    DeviceAlertDto create(DeviceAlertDto request);
    DeviceAlertDto update(Long id, DeviceAlertDto request);
    void delete(Long id);

    long countActive();
    java.util.List<DeviceAlertDto> listActive();
    DeviceAlertDto activate(Long id);
    DeviceAlertDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<DeviceAlertDto> createBulk(java.util.List<DeviceAlertDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
