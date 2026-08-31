package com.domainverse.service.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.AttendanceDto;
import org.springframework.data.domain.Pageable;

public interface AttendanceService {

    PageResponse<AttendanceDto> getAll(Pageable pageable);

    AttendanceDto getById(Long id);

    AttendanceDto create(AttendanceDto request);

    AttendanceDto update(Long id, AttendanceDto request);

    void delete(Long id);

    long countActive();
    java.util.List<AttendanceDto> listActive();
    AttendanceDto activate(Long id);
    AttendanceDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<AttendanceDto> createBulk(java.util.List<AttendanceDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
