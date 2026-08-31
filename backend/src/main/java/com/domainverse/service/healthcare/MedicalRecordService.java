package com.domainverse.service.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.MedicalRecordDto;
import org.springframework.data.domain.Pageable;

public interface MedicalRecordService {

    PageResponse<MedicalRecordDto> getAll(Pageable pageable);

    MedicalRecordDto getById(Long id);

    MedicalRecordDto create(MedicalRecordDto request);

    MedicalRecordDto update(Long id, MedicalRecordDto request);

    void delete(Long id);

    long countActive();
    java.util.List<MedicalRecordDto> listActive();
    MedicalRecordDto activate(Long id);
    MedicalRecordDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<MedicalRecordDto> createBulk(java.util.List<MedicalRecordDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
