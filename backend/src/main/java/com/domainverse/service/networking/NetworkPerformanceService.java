package com.domainverse.service.networking;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkPerformanceDto;
import org.springframework.data.domain.Pageable;

public interface NetworkPerformanceService {

    PageResponse<NetworkPerformanceDto> getAll(Pageable pageable);

    NetworkPerformanceDto getById(Long id);

    NetworkPerformanceDto create(NetworkPerformanceDto request);

    NetworkPerformanceDto update(Long id, NetworkPerformanceDto request);

    void delete(Long id);

    long countActive();
    java.util.List<NetworkPerformanceDto> listActive();
    NetworkPerformanceDto activate(Long id);
    NetworkPerformanceDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<NetworkPerformanceDto> createBulk(java.util.List<NetworkPerformanceDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
