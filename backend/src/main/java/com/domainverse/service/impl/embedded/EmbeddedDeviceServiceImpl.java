package com.domainverse.service.impl.embedded;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.embedded.EmbeddedDeviceDto;
import com.domainverse.entity.embedded.EmbeddedDevice;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.embedded.EmbeddedDeviceRepository;
import com.domainverse.service.embedded.EmbeddedDeviceService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmbeddedDeviceServiceImpl implements EmbeddedDeviceService {

    private final EmbeddedDeviceRepository repository;

    public EmbeddedDeviceServiceImpl(EmbeddedDeviceRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<EmbeddedDeviceDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(EmbeddedDeviceDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public EmbeddedDeviceDto getById(Long id) { return EmbeddedDeviceDto.fromEntity(find(id)); }

    @Override @Transactional
    public EmbeddedDeviceDto create(EmbeddedDeviceDto request) {
        EmbeddedDevice e = EmbeddedDevice.builder().build(); map(request, e); e.setIsActive(true);
        return EmbeddedDeviceDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public EmbeddedDeviceDto update(Long id, EmbeddedDeviceDto request) {
        EmbeddedDevice e = find(id); map(request, e); return EmbeddedDeviceDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { EmbeddedDevice e = find(id); e.setIsActive(false); repository.save(e); }

    private EmbeddedDevice find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("EmbeddedDevice", "id", id));
    }

    private void map(EmbeddedDeviceDto dto, EmbeddedDevice entity) {
        if (dto.getDeviceCode() != null) entity.setDeviceCode(dto.getDeviceCode());
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getDeviceType() != null) entity.setDeviceType(dto.getDeviceType());
        if (dto.getSerialNumber() != null) entity.setSerialNumber(dto.getSerialNumber());
        if (dto.getFirmwareVersion() != null) entity.setFirmwareVersion(dto.getFirmwareVersion());
        if (dto.getStatus() != null) { try { entity.setStatus(EmbeddedDevice.EmbedStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getLocation() != null) entity.setLocation(dto.getLocation());
        if (dto.getLastSeenAt() != null) entity.setLastSeenAt(dto.getLastSeenAt());
        if (dto.getIpAddress() != null) entity.setIpAddress(dto.getIpAddress());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<EmbeddedDeviceDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(EmbeddedDeviceDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public EmbeddedDeviceDto activate(Long id) {
        EmbeddedDevice entity = find(id);
        entity.setIsActive(true);
        return EmbeddedDeviceDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public EmbeddedDeviceDto deactivate(Long id) {
        EmbeddedDevice entity = find(id);
        entity.setIsActive(false);
        return EmbeddedDeviceDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<EmbeddedDeviceDto> createBulk(java.util.List<EmbeddedDeviceDto> requests) {
        java.util.List<EmbeddedDeviceDto> results = new java.util.ArrayList<>();
        for (EmbeddedDeviceDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<EmbeddedDeviceDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(EmbeddedDeviceDto::fromEntity);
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
    public java.util.List<EmbeddedDeviceDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(EmbeddedDeviceDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<EmbeddedDeviceDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(EmbeddedDeviceDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (EmbeddedDevice entity : repository.findAll()) {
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
    public EmbeddedDeviceDto duplicate(Long id) {
        EmbeddedDevice source = find(id);
        EmbeddedDevice copy = EmbeddedDevice.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return EmbeddedDeviceDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
