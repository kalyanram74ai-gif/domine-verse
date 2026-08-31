package com.domainverse.service.impl.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.FarmDto;
import com.domainverse.entity.agriculture.Farm;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.agriculture.FarmRepository;
import com.domainverse.service.agriculture.FarmService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FarmServiceImpl implements FarmService {

    private final FarmRepository repository;

    public FarmServiceImpl(FarmRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<FarmDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(FarmDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public FarmDto getById(Long id) { return FarmDto.fromEntity(find(id)); }

    @Override @Transactional
    public FarmDto create(FarmDto request) {
        Farm e = Farm.builder().build(); map(request, e); e.setIsActive(true);
        return FarmDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public FarmDto update(Long id, FarmDto request) {
        Farm e = find(id); map(request, e); return FarmDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Farm e = find(id); e.setIsActive(false); repository.save(e); }

    private Farm find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Farm", "id", id));
    }

    private void map(FarmDto dto, Farm entity) {
        if (dto.getFarmCode() != null) entity.setFarmCode(dto.getFarmCode());
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getOwnerId() != null) entity.setOwnerId(dto.getOwnerId());
        if (dto.getLocation() != null) entity.setLocation(dto.getLocation());
        if (dto.getSizeHectares() != null) entity.setSizeHectares(dto.getSizeHectares());
        if (dto.getSoilType() != null) entity.setSoilType(dto.getSoilType());
        if (dto.getStatus() != null) { try { entity.setStatus(Farm.FarmStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<FarmDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(FarmDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public FarmDto activate(Long id) {
        Farm entity = find(id);
        entity.setIsActive(true);
        return FarmDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public FarmDto deactivate(Long id) {
        Farm entity = find(id);
        entity.setIsActive(false);
        return FarmDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<FarmDto> createBulk(java.util.List<FarmDto> requests) {
        java.util.List<FarmDto> results = new java.util.ArrayList<>();
        for (FarmDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<FarmDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(FarmDto::fromEntity);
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
    public java.util.List<FarmDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(FarmDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<FarmDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(FarmDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Farm entity : repository.findAll()) {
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
    public FarmDto duplicate(Long id) {
        Farm source = find(id);
        Farm copy = Farm.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return FarmDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
