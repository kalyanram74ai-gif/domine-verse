package com.domainverse.service.impl.networking;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkPerformanceDto;
import com.domainverse.entity.networking.NetworkPerformance;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.networking.NetworkPerformanceRepository;
import com.domainverse.service.networking.NetworkPerformanceService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NetworkPerformanceServiceImpl implements NetworkPerformanceService {

    private final NetworkPerformanceRepository repository;

    public NetworkPerformanceServiceImpl(NetworkPerformanceRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<NetworkPerformanceDto> getAll(Pageable pageable) {
        Page<NetworkPerformance> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(NetworkPerformanceDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public NetworkPerformanceDto getById(Long id) {
        return NetworkPerformanceDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public NetworkPerformanceDto create(NetworkPerformanceDto request) {
        NetworkPerformance entity = NetworkPerformance.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return NetworkPerformanceDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public NetworkPerformanceDto update(Long id, NetworkPerformanceDto request) {
        NetworkPerformance entity = find(id);
        mapDtoToEntity(request, entity);
        return NetworkPerformanceDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        NetworkPerformance entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private NetworkPerformance find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("NetworkPerformance", "id", id));
    }

    private void mapDtoToEntity(NetworkPerformanceDto dto, NetworkPerformance entity) {
        if (dto.getDeviceId() != null) entity.setDeviceId(dto.getDeviceId());
        if (dto.getMetricType() != null) entity.setMetricType(dto.getMetricType());
        if (dto.getValue() != null) entity.setValue(dto.getValue());
        if (dto.getUnit() != null) entity.setUnit(dto.getUnit());
        if (dto.getRecordedAt() != null) entity.setRecordedAt(dto.getRecordedAt());
        if (dto.getMinValue() != null) entity.setMinValue(dto.getMinValue());
        if (dto.getMaxValue() != null) entity.setMaxValue(dto.getMaxValue());
        if (dto.getAvgValue() != null) entity.setAvgValue(dto.getAvgValue());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<NetworkPerformanceDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(NetworkPerformanceDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public NetworkPerformanceDto activate(Long id) {
        NetworkPerformance entity = find(id);
        entity.setIsActive(true);
        return NetworkPerformanceDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public NetworkPerformanceDto deactivate(Long id) {
        NetworkPerformance entity = find(id);
        entity.setIsActive(false);
        return NetworkPerformanceDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<NetworkPerformanceDto> createBulk(java.util.List<NetworkPerformanceDto> requests) {
        java.util.List<NetworkPerformanceDto> results = new java.util.ArrayList<>();
        for (NetworkPerformanceDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<NetworkPerformanceDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(NetworkPerformanceDto::fromEntity);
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
    public java.util.List<NetworkPerformanceDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(NetworkPerformanceDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<NetworkPerformanceDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(NetworkPerformanceDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (NetworkPerformance entity : repository.findAll()) {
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
    public NetworkPerformanceDto duplicate(Long id) {
        NetworkPerformance source = find(id);
        NetworkPerformance copy = NetworkPerformance.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return NetworkPerformanceDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
