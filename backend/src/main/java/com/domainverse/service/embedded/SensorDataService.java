package com.domainverse.service.embedded;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.embedded.SensorDataDto;
import org.springframework.data.domain.Pageable;

public interface SensorDataService {
    PageResponse<SensorDataDto> getAll(Pageable pageable);
    SensorDataDto getById(Long id);
    SensorDataDto create(SensorDataDto request);
    SensorDataDto update(Long id, SensorDataDto request);
    void delete(Long id);

    long countActive();
    java.util.List<SensorDataDto> listActive();
    SensorDataDto activate(Long id);
    SensorDataDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<SensorDataDto> createBulk(java.util.List<SensorDataDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
