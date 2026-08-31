package com.domainverse.service.logistics;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.logistics.RouteDto;
import org.springframework.data.domain.Pageable;

public interface RouteService {

    PageResponse<RouteDto> getAll(Pageable pageable);

    RouteDto getById(Long id);

    RouteDto create(RouteDto request);

    RouteDto update(Long id, RouteDto request);

    void delete(Long id);

    long countActive();
    java.util.List<RouteDto> listActive();
    RouteDto activate(Long id);
    RouteDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<RouteDto> createBulk(java.util.List<RouteDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
