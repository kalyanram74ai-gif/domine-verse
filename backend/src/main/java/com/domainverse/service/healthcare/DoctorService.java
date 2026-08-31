package com.domainverse.service.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.DoctorDto;
import org.springframework.data.domain.Pageable;

public interface DoctorService {

    PageResponse<DoctorDto> getAll(Pageable pageable);

    DoctorDto getById(Long id);

    DoctorDto create(DoctorDto request);

    DoctorDto update(Long id, DoctorDto request);

    void delete(Long id);

    long countActive();
    java.util.List<DoctorDto> listActive();
    DoctorDto activate(Long id);
    DoctorDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<DoctorDto> createBulk(java.util.List<DoctorDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
