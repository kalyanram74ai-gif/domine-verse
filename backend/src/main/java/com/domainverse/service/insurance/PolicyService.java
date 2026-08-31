package com.domainverse.service.insurance;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.insurance.PolicyDto;
import org.springframework.data.domain.Pageable;

public interface PolicyService {
    PageResponse<PolicyDto> getAll(Pageable pageable);
    PolicyDto getById(Long id);
    PolicyDto create(PolicyDto request);
    PolicyDto update(Long id, PolicyDto request);
    void delete(Long id);

    long countActive();
    java.util.List<PolicyDto> listActive();
    PolicyDto activate(Long id);
    PolicyDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<PolicyDto> createBulk(java.util.List<PolicyDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
