package com.domainverse.service.embedded;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.embedded.DeviceConfigDto;
import org.springframework.data.domain.Pageable;

public interface DeviceConfigService {
    PageResponse<DeviceConfigDto> getAll(Pageable pageable);
    DeviceConfigDto getById(Long id);
    DeviceConfigDto create(DeviceConfigDto request);
    DeviceConfigDto update(Long id, DeviceConfigDto request);
    void delete(Long id);

    long countActive();
    java.util.List<DeviceConfigDto> listActive();
    DeviceConfigDto activate(Long id);
    DeviceConfigDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<DeviceConfigDto> createBulk(java.util.List<DeviceConfigDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
