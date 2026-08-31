package com.domainverse.service.logistics;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.logistics.VehicleDto;
import org.springframework.data.domain.Pageable;

public interface VehicleService {

    PageResponse<VehicleDto> getAll(Pageable pageable);

    VehicleDto getById(Long id);

    VehicleDto create(VehicleDto request);

    VehicleDto update(Long id, VehicleDto request);

    void delete(Long id);

    long countActive();
    java.util.List<VehicleDto> listActive();
    VehicleDto activate(Long id);
    VehicleDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<VehicleDto> createBulk(java.util.List<VehicleDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
