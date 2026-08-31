package com.domainverse.service.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.PrescriptionDto;
import org.springframework.data.domain.Pageable;

public interface PrescriptionService {

    PageResponse<PrescriptionDto> getAll(Pageable pageable);

    PrescriptionDto getById(Long id);

    PrescriptionDto create(PrescriptionDto request);

    PrescriptionDto update(Long id, PrescriptionDto request);

    void delete(Long id);

    long countActive();
    java.util.List<PrescriptionDto> listActive();
    PrescriptionDto activate(Long id);
    PrescriptionDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<PrescriptionDto> createBulk(java.util.List<PrescriptionDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
