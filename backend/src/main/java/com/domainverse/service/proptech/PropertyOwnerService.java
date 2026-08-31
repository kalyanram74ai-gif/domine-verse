package com.domainverse.service.proptech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.proptech.PropertyOwnerDto;
import org.springframework.data.domain.Pageable;

public interface PropertyOwnerService {
    PageResponse<PropertyOwnerDto> getAll(Pageable pageable);
    PropertyOwnerDto getById(Long id);
    PropertyOwnerDto create(PropertyOwnerDto request);
    PropertyOwnerDto update(Long id, PropertyOwnerDto request);
    void delete(Long id);

    long countActive();
    java.util.List<PropertyOwnerDto> listActive();
    PropertyOwnerDto activate(Long id);
    PropertyOwnerDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<PropertyOwnerDto> createBulk(java.util.List<PropertyOwnerDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
