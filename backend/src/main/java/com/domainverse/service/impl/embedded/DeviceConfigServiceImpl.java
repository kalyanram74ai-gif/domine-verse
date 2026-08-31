package com.domainverse.service.impl.embedded;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.embedded.DeviceConfigDto;
import com.domainverse.entity.embedded.DeviceConfig;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.embedded.DeviceConfigRepository;
import com.domainverse.service.embedded.DeviceConfigService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DeviceConfigServiceImpl implements DeviceConfigService {

    private final DeviceConfigRepository repository;

    public DeviceConfigServiceImpl(DeviceConfigRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<DeviceConfigDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(DeviceConfigDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public DeviceConfigDto getById(Long id) { return DeviceConfigDto.fromEntity(find(id)); }

    @Override @Transactional
    public DeviceConfigDto create(DeviceConfigDto request) {
        DeviceConfig e = DeviceConfig.builder().build(); map(request, e); e.setIsActive(true);
        return DeviceConfigDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public DeviceConfigDto update(Long id, DeviceConfigDto request) {
        DeviceConfig e = find(id); map(request, e); return DeviceConfigDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { DeviceConfig e = find(id); e.setIsActive(false); repository.save(e); }

    private DeviceConfig find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("DeviceConfig", "id", id));
    }

    private void map(DeviceConfigDto dto, DeviceConfig entity) {
        if (dto.getDeviceId() != null) entity.setDeviceId(dto.getDeviceId());
        if (dto.getConfigKey() != null) entity.setConfigKey(dto.getConfigKey());
        if (dto.getConfigValue() != null) entity.setConfigValue(dto.getConfigValue());
        if (dto.getUpdatedAt() != null) entity.setUpdatedAt(dto.getUpdatedAt());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<DeviceConfigDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(DeviceConfigDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public DeviceConfigDto activate(Long id) {
        DeviceConfig entity = find(id);
        entity.setIsActive(true);
        return DeviceConfigDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public DeviceConfigDto deactivate(Long id) {
        DeviceConfig entity = find(id);
        entity.setIsActive(false);
        return DeviceConfigDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<DeviceConfigDto> createBulk(java.util.List<DeviceConfigDto> requests) {
        java.util.List<DeviceConfigDto> results = new java.util.ArrayList<>();
        for (DeviceConfigDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<DeviceConfigDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(DeviceConfigDto::fromEntity);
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
    public java.util.List<DeviceConfigDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(DeviceConfigDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<DeviceConfigDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(DeviceConfigDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (DeviceConfig entity : repository.findAll()) {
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
    public DeviceConfigDto duplicate(Long id) {
        DeviceConfig source = find(id);
        DeviceConfig copy = DeviceConfig.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return DeviceConfigDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
