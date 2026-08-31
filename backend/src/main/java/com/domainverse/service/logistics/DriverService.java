package com.domainverse.service.logistics;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.logistics.DriverDto;
import org.springframework.data.domain.Pageable;

public interface DriverService {

    PageResponse<DriverDto> getAll(Pageable pageable);

    DriverDto getById(Long id);

    DriverDto create(DriverDto request);

    DriverDto update(Long id, DriverDto request);

    void delete(Long id);

    long countActive();
    java.util.List<DriverDto> listActive();
    DriverDto activate(Long id);
    DriverDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<DriverDto> createBulk(java.util.List<DriverDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
