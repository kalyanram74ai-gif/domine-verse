package com.domainverse.service.logistics;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.logistics.WarehouseDto;
import org.springframework.data.domain.Pageable;

public interface WarehouseService {

    PageResponse<WarehouseDto> getAll(Pageable pageable);

    WarehouseDto getById(Long id);

    WarehouseDto create(WarehouseDto request);

    WarehouseDto update(Long id, WarehouseDto request);

    void delete(Long id);

    long countActive();
    java.util.List<WarehouseDto> listActive();
    WarehouseDto activate(Long id);
    WarehouseDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<WarehouseDto> createBulk(java.util.List<WarehouseDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
