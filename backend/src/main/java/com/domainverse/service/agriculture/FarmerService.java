package com.domainverse.service.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.FarmerDto;
import org.springframework.data.domain.Pageable;

public interface FarmerService {
    PageResponse<FarmerDto> getAll(Pageable pageable);
    FarmerDto getById(Long id);
    FarmerDto create(FarmerDto request);
    FarmerDto update(Long id, FarmerDto request);
    void delete(Long id);

    long countActive();
    java.util.List<FarmerDto> listActive();
    FarmerDto activate(Long id);
    FarmerDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<FarmerDto> createBulk(java.util.List<FarmerDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
