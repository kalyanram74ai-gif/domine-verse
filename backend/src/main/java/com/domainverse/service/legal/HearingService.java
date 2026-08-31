package com.domainverse.service.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.HearingDto;
import org.springframework.data.domain.Pageable;

public interface HearingService {
    PageResponse<HearingDto> getAll(Pageable pageable);
    HearingDto getById(Long id);
    HearingDto create(HearingDto request);
    HearingDto update(Long id, HearingDto request);
    void delete(Long id);

    long countActive();
    java.util.List<HearingDto> listActive();
    HearingDto activate(Long id);
    HearingDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<HearingDto> createBulk(java.util.List<HearingDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
