package com.domainverse.service.networking;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkLogDto;
import org.springframework.data.domain.Pageable;

public interface NetworkLogService {

    PageResponse<NetworkLogDto> getAll(Pageable pageable);

    NetworkLogDto getById(Long id);

    NetworkLogDto create(NetworkLogDto request);

    NetworkLogDto update(Long id, NetworkLogDto request);

    void delete(Long id);

    long countActive();
    java.util.List<NetworkLogDto> listActive();
    NetworkLogDto activate(Long id);
    NetworkLogDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<NetworkLogDto> createBulk(java.util.List<NetworkLogDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
