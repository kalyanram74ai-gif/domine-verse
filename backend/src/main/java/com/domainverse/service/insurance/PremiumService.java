package com.domainverse.service.insurance;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.insurance.PremiumDto;
import org.springframework.data.domain.Pageable;

public interface PremiumService {
    PageResponse<PremiumDto> getAll(Pageable pageable);
    PremiumDto getById(Long id);
    PremiumDto create(PremiumDto request);
    PremiumDto update(Long id, PremiumDto request);
    void delete(Long id);

    long countActive();
    java.util.List<PremiumDto> listActive();
    PremiumDto activate(Long id);
    PremiumDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<PremiumDto> createBulk(java.util.List<PremiumDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
