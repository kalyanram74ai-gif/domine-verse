package com.domainverse.service.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.CropDto;
import org.springframework.data.domain.Pageable;

public interface CropService {
    PageResponse<CropDto> getAll(Pageable pageable);
    CropDto getById(Long id);
    CropDto create(CropDto request);
    CropDto update(Long id, CropDto request);
    void delete(Long id);

    long countActive();
    java.util.List<CropDto> listActive();
    CropDto activate(Long id);
    CropDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<CropDto> createBulk(java.util.List<CropDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
