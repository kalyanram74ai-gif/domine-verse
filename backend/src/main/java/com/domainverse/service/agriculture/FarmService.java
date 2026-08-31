package com.domainverse.service.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.FarmDto;
import org.springframework.data.domain.Pageable;

public interface FarmService {
    PageResponse<FarmDto> getAll(Pageable pageable);
    FarmDto getById(Long id);
    FarmDto create(FarmDto request);
    FarmDto update(Long id, FarmDto request);
    void delete(Long id);

    long countActive();
    java.util.List<FarmDto> listActive();
    FarmDto activate(Long id);
    FarmDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<FarmDto> createBulk(java.util.List<FarmDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
