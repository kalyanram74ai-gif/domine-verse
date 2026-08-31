package com.domainverse.service.insurance;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.insurance.ClaimDto;
import org.springframework.data.domain.Pageable;

public interface ClaimService {
    PageResponse<ClaimDto> getAll(Pageable pageable);
    ClaimDto getById(Long id);
    ClaimDto create(ClaimDto request);
    ClaimDto update(Long id, ClaimDto request);
    void delete(Long id);

    long countActive();
    java.util.List<ClaimDto> listActive();
    ClaimDto activate(Long id);
    ClaimDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<ClaimDto> createBulk(java.util.List<ClaimDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
