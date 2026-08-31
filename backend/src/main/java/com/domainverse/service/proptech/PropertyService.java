package com.domainverse.service.proptech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.proptech.PropertyDto;
import org.springframework.data.domain.Pageable;

public interface PropertyService {
    PageResponse<PropertyDto> getAll(Pageable pageable);
    PropertyDto getById(Long id);
    PropertyDto create(PropertyDto request);
    PropertyDto update(Long id, PropertyDto request);
    void delete(Long id);

    long countActive();
    java.util.List<PropertyDto> listActive();
    PropertyDto activate(Long id);
    PropertyDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<PropertyDto> createBulk(java.util.List<PropertyDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
