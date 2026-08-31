package com.domainverse.service.proptech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.proptech.TenantDto;
import org.springframework.data.domain.Pageable;

public interface TenantService {
    PageResponse<TenantDto> getAll(Pageable pageable);
    TenantDto getById(Long id);
    TenantDto create(TenantDto request);
    TenantDto update(Long id, TenantDto request);
    void delete(Long id);

    long countActive();
    java.util.List<TenantDto> listActive();
    TenantDto activate(Long id);
    TenantDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<TenantDto> createBulk(java.util.List<TenantDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
