package com.domainverse.service.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.PatientDto;
import org.springframework.data.domain.Pageable;

public interface PatientService {

    PageResponse<PatientDto> getAll(Pageable pageable);

    PatientDto getById(Long id);

    PatientDto create(PatientDto request);

    PatientDto update(Long id, PatientDto request);

    void delete(Long id);

    long countActive();
    java.util.List<PatientDto> listActive();
    PatientDto activate(Long id);
    PatientDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<PatientDto> createBulk(java.util.List<PatientDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
