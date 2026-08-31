package com.domainverse.service.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.SoilReadingDto;
import org.springframework.data.domain.Pageable;

public interface SoilReadingService {
    PageResponse<SoilReadingDto> getAll(Pageable pageable);
    SoilReadingDto getById(Long id);
    SoilReadingDto create(SoilReadingDto request);
    SoilReadingDto update(Long id, SoilReadingDto request);
    void delete(Long id);

    long countActive();
    java.util.List<SoilReadingDto> listActive();
    SoilReadingDto activate(Long id);
    SoilReadingDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<SoilReadingDto> createBulk(java.util.List<SoilReadingDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
