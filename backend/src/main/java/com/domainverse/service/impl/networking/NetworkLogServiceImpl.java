package com.domainverse.service.impl.networking;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkLogDto;
import com.domainverse.entity.networking.NetworkLog;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.networking.NetworkLogRepository;
import com.domainverse.service.networking.NetworkLogService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NetworkLogServiceImpl implements NetworkLogService {

    private final NetworkLogRepository repository;

    public NetworkLogServiceImpl(NetworkLogRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<NetworkLogDto> getAll(Pageable pageable) {
        Page<NetworkLog> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(NetworkLogDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public NetworkLogDto getById(Long id) {
        return NetworkLogDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public NetworkLogDto create(NetworkLogDto request) {
        NetworkLog entity = NetworkLog.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return NetworkLogDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public NetworkLogDto update(Long id, NetworkLogDto request) {
        NetworkLog entity = find(id);
        mapDtoToEntity(request, entity);
        return NetworkLogDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        NetworkLog entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private NetworkLog find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("NetworkLog", "id", id));
    }

    private void mapDtoToEntity(NetworkLogDto dto, NetworkLog entity) {
        if (dto.getDeviceId() != null) entity.setDeviceId(dto.getDeviceId());
        if (dto.getLogLevel() != null) entity.setLogLevel(dto.getLogLevel());
        if (dto.getEventType() != null) entity.setEventType(dto.getEventType());
        if (dto.getMessage() != null) entity.setMessage(dto.getMessage());
        if (dto.getSourceIp() != null) entity.setSourceIp(dto.getSourceIp());
        if (dto.getDestinationIp() != null) entity.setDestinationIp(dto.getDestinationIp());
        if (dto.getProtocol() != null) entity.setProtocol(dto.getProtocol());
        if (dto.getPort() != null) entity.setPort(dto.getPort());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<NetworkLogDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(NetworkLogDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public NetworkLogDto activate(Long id) {
        NetworkLog entity = find(id);
        entity.setIsActive(true);
        return NetworkLogDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public NetworkLogDto deactivate(Long id) {
        NetworkLog entity = find(id);
        entity.setIsActive(false);
        return NetworkLogDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<NetworkLogDto> createBulk(java.util.List<NetworkLogDto> requests) {
        java.util.List<NetworkLogDto> results = new java.util.ArrayList<>();
        for (NetworkLogDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<NetworkLogDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(NetworkLogDto::fromEntity);
    }

    @Transactional
    public void softDeleteAll(java.util.List<Long> ids) {
        for (Long id : ids) {
            repository.findById(id).ifPresent(e -> {
                e.setIsActive(false);
                repository.save(e);
            });
        }
    }


    @Transactional(readOnly = true)
    public java.util.Map<String, Object> getSummary() {
        java.util.Map<String, Object> summary = new java.util.LinkedHashMap<>();
        summary.put("total", repository.count());
        summary.put("active", repository.countByIsActiveTrue());
        summary.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return summary;
    }

    @Transactional(readOnly = true)
    public java.util.List<NetworkLogDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(NetworkLogDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<NetworkLogDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(NetworkLogDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (NetworkLog entity : repository.findAll()) {
            if (entity.getCreatedAt() != null && entity.getCreatedAt().isBefore(cutoff)
                    && Boolean.TRUE.equals(entity.getIsActive())) {
                entity.setIsActive(false);
                repository.save(entity);
                count++;
            }
        }
        return count;
    }

    @Transactional(readOnly = true)
    public boolean anyActive() {
        return repository.countByIsActiveTrue() > 0;
    }

    @Transactional
    public NetworkLogDto duplicate(Long id) {
        NetworkLog source = find(id);
        NetworkLog copy = NetworkLog.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return NetworkLogDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
