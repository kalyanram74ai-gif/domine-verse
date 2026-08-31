package com.domainverse.service.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.HarvestDto;
import org.springframework.data.domain.Pageable;

public interface HarvestService {
    PageResponse<HarvestDto> getAll(Pageable pageable);
    HarvestDto getById(Long id);
    HarvestDto create(HarvestDto request);
    HarvestDto update(Long id, HarvestDto request);
    void delete(Long id);

    long countActive();
    java.util.List<HarvestDto> listActive();
    HarvestDto activate(Long id);
    HarvestDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<HarvestDto> createBulk(java.util.List<HarvestDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
