package com.domainverse.service.networking;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkDeviceDto;
import org.springframework.data.domain.Pageable;

public interface NetworkDeviceService {

    PageResponse<NetworkDeviceDto> getAll(Pageable pageable);

    NetworkDeviceDto getById(Long id);

    NetworkDeviceDto create(NetworkDeviceDto request);

    NetworkDeviceDto update(Long id, NetworkDeviceDto request);

    void delete(Long id);

    long countActive();
    java.util.List<NetworkDeviceDto> listActive();
    NetworkDeviceDto activate(Long id);
    NetworkDeviceDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<NetworkDeviceDto> createBulk(java.util.List<NetworkDeviceDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
