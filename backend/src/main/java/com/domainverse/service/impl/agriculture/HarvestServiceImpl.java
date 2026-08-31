package com.domainverse.service.impl.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.HarvestDto;
import com.domainverse.entity.agriculture.Harvest;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.agriculture.HarvestRepository;
import com.domainverse.service.agriculture.HarvestService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HarvestServiceImpl implements HarvestService {

    private final HarvestRepository repository;

    public HarvestServiceImpl(HarvestRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<HarvestDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(HarvestDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public HarvestDto getById(Long id) { return HarvestDto.fromEntity(find(id)); }

    @Override @Transactional
    public HarvestDto create(HarvestDto request) {
        Harvest e = Harvest.builder().build(); map(request, e); e.setIsActive(true);
        return HarvestDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public HarvestDto update(Long id, HarvestDto request) {
        Harvest e = find(id); map(request, e); return HarvestDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Harvest e = find(id); e.setIsActive(false); repository.save(e); }

    private Harvest find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Harvest", "id", id));
    }

    private void map(HarvestDto dto, Harvest entity) {
        if (dto.getCropId() != null) entity.setCropId(dto.getCropId());
        if (dto.getFarmId() != null) entity.setFarmId(dto.getFarmId());
        if (dto.getHarvestDate() != null) entity.setHarvestDate(dto.getHarvestDate());
        if (dto.getQuantity() != null) entity.setQuantity(dto.getQuantity());
        if (dto.getUnit() != null) entity.setUnit(dto.getUnit());
        if (dto.getQuality() != null) entity.setQuality(dto.getQuality());
        if (dto.getStorageLocation() != null) entity.setStorageLocation(dto.getStorageLocation());
        if (dto.getStatus() != null) { try { entity.setStatus(Harvest.HarvestStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<HarvestDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(HarvestDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public HarvestDto activate(Long id) {
        Harvest entity = find(id);
        entity.setIsActive(true);
        return HarvestDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public HarvestDto deactivate(Long id) {
        Harvest entity = find(id);
        entity.setIsActive(false);
        return HarvestDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<HarvestDto> createBulk(java.util.List<HarvestDto> requests) {
        java.util.List<HarvestDto> results = new java.util.ArrayList<>();
        for (HarvestDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<HarvestDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(HarvestDto::fromEntity);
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
    public java.util.List<HarvestDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(HarvestDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<HarvestDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(HarvestDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Harvest entity : repository.findAll()) {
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
    public HarvestDto duplicate(Long id) {
        Harvest source = find(id);
        Harvest copy = Harvest.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return HarvestDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
