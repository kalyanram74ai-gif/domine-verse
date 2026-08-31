package com.domainverse.service.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.MarkDto;
import org.springframework.data.domain.Pageable;

public interface MarkService {

    PageResponse<MarkDto> getAll(Pageable pageable);

    MarkDto getById(Long id);

    MarkDto create(MarkDto request);

    MarkDto update(Long id, MarkDto request);

    void delete(Long id);

    long countActive();
    java.util.List<MarkDto> listActive();
    MarkDto activate(Long id);
    MarkDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<MarkDto> createBulk(java.util.List<MarkDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
