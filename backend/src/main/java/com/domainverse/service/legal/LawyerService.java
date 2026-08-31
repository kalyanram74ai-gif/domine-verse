package com.domainverse.service.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.LawyerDto;
import org.springframework.data.domain.Pageable;

public interface LawyerService {
    PageResponse<LawyerDto> getAll(Pageable pageable);
    LawyerDto getById(Long id);
    LawyerDto create(LawyerDto request);
    LawyerDto update(Long id, LawyerDto request);
    void delete(Long id);

    long countActive();
    java.util.List<LawyerDto> listActive();
    LawyerDto activate(Long id);
    LawyerDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<LawyerDto> createBulk(java.util.List<LawyerDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
