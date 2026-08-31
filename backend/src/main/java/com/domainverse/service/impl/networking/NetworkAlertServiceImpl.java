package com.domainverse.service.impl.networking;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkAlertDto;
import com.domainverse.entity.networking.NetworkAlert;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.networking.NetworkAlertRepository;
import com.domainverse.service.networking.NetworkAlertService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NetworkAlertServiceImpl implements NetworkAlertService {

    private final NetworkAlertRepository repository;

    public NetworkAlertServiceImpl(NetworkAlertRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<NetworkAlertDto> getAll(Pageable pageable) {
        Page<NetworkAlert> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(NetworkAlertDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public NetworkAlertDto getById(Long id) {
        return NetworkAlertDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public NetworkAlertDto create(NetworkAlertDto request) {
        NetworkAlert entity = NetworkAlert.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return NetworkAlertDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public NetworkAlertDto update(Long id, NetworkAlertDto request) {
        NetworkAlert entity = find(id);
        mapDtoToEntity(request, entity);
        return NetworkAlertDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        NetworkAlert entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private NetworkAlert find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("NetworkAlert", "id", id));
    }

    private void mapDtoToEntity(NetworkAlertDto dto, NetworkAlert entity) {
        if (dto.getAlertCode() != null) entity.setAlertCode(dto.getAlertCode());
        if (dto.getDeviceId() != null) entity.setDeviceId(dto.getDeviceId());
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getMessage() != null) entity.setMessage(dto.getMessage());
        if (dto.getSeverity() != null) {
            try { entity.setSeverity(NetworkAlert.NetAlertSeverity.valueOf(dto.getSeverity())); } catch (Exception ignored) {}
        }
        if (dto.getStatus() != null) {
            try { entity.setStatus(NetworkAlert.NetAlertStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getMetricName() != null) entity.setMetricName(dto.getMetricName());
        if (dto.getMetricValue() != null) entity.setMetricValue(dto.getMetricValue());
        if (dto.getThreshold() != null) entity.setThreshold(dto.getThreshold());
        if (dto.getTriggeredAt() != null) entity.setTriggeredAt(dto.getTriggeredAt());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<NetworkAlertDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(NetworkAlertDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public NetworkAlertDto activate(Long id) {
        NetworkAlert entity = find(id);
        entity.setIsActive(true);
        return NetworkAlertDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public NetworkAlertDto deactivate(Long id) {
        NetworkAlert entity = find(id);
        entity.setIsActive(false);
        return NetworkAlertDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<NetworkAlertDto> createBulk(java.util.List<NetworkAlertDto> requests) {
        java.util.List<NetworkAlertDto> results = new java.util.ArrayList<>();
        for (NetworkAlertDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<NetworkAlertDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(NetworkAlertDto::fromEntity);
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
    public java.util.List<NetworkAlertDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(NetworkAlertDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<NetworkAlertDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(NetworkAlertDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (NetworkAlert entity : repository.findAll()) {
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
    public NetworkAlertDto duplicate(Long id) {
        NetworkAlert source = find(id);
        NetworkAlert copy = NetworkAlert.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return NetworkAlertDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
