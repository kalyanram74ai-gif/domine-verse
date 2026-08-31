package com.domainverse.service.logistics;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.logistics.ShipmentDto;
import org.springframework.data.domain.Pageable;

public interface ShipmentService {

    PageResponse<ShipmentDto> getAll(Pageable pageable);

    ShipmentDto getById(Long id);

    ShipmentDto create(ShipmentDto request);

    ShipmentDto update(Long id, ShipmentDto request);

    void delete(Long id);

    long countActive();
    java.util.List<ShipmentDto> listActive();
    ShipmentDto activate(Long id);
    ShipmentDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<ShipmentDto> createBulk(java.util.List<ShipmentDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
