package com.domainverse.service.networking;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkAlertDto;
import org.springframework.data.domain.Pageable;

public interface NetworkAlertService {

    PageResponse<NetworkAlertDto> getAll(Pageable pageable);

    NetworkAlertDto getById(Long id);

    NetworkAlertDto create(NetworkAlertDto request);

    NetworkAlertDto update(Long id, NetworkAlertDto request);

    void delete(Long id);

    long countActive();
    java.util.List<NetworkAlertDto> listActive();
    NetworkAlertDto activate(Long id);
    NetworkAlertDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<NetworkAlertDto> createBulk(java.util.List<NetworkAlertDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
