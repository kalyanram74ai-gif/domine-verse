package com.domainverse.service.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.AppointmentDto;
import org.springframework.data.domain.Pageable;

public interface AppointmentService {

    PageResponse<AppointmentDto> getAll(Pageable pageable);

    AppointmentDto getById(Long id);

    AppointmentDto create(AppointmentDto request);

    AppointmentDto update(Long id, AppointmentDto request);

    void delete(Long id);

    long countActive();
    java.util.List<AppointmentDto> listActive();
    AppointmentDto activate(Long id);
    AppointmentDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<AppointmentDto> createBulk(java.util.List<AppointmentDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
