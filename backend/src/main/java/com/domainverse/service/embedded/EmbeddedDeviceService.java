package com.domainverse.service.embedded;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.embedded.EmbeddedDeviceDto;
import org.springframework.data.domain.Pageable;

public interface EmbeddedDeviceService {
    PageResponse<EmbeddedDeviceDto> getAll(Pageable pageable);
    EmbeddedDeviceDto getById(Long id);
    EmbeddedDeviceDto create(EmbeddedDeviceDto request);
    EmbeddedDeviceDto update(Long id, EmbeddedDeviceDto request);
    void delete(Long id);

    long countActive();
    java.util.List<EmbeddedDeviceDto> listActive();
    EmbeddedDeviceDto activate(Long id);
    EmbeddedDeviceDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<EmbeddedDeviceDto> createBulk(java.util.List<EmbeddedDeviceDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
