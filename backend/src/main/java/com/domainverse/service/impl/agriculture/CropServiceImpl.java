package com.domainverse.service.impl.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.CropDto;
import com.domainverse.entity.agriculture.Crop;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.agriculture.CropRepository;
import com.domainverse.service.agriculture.CropService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CropServiceImpl implements CropService {

    private final CropRepository repository;

    public CropServiceImpl(CropRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<CropDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(CropDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public CropDto getById(Long id) { return CropDto.fromEntity(find(id)); }

    @Override @Transactional
    public CropDto create(CropDto request) {
        Crop e = Crop.builder().build(); map(request, e); e.setIsActive(true);
        return CropDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public CropDto update(Long id, CropDto request) {
        Crop e = find(id); map(request, e); return CropDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Crop e = find(id); e.setIsActive(false); repository.save(e); }

    private Crop find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Crop", "id", id));
    }

    private void map(CropDto dto, Crop entity) {
        if (dto.getCropCode() != null) entity.setCropCode(dto.getCropCode());
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getFarmId() != null) entity.setFarmId(dto.getFarmId());
        if (dto.getVariety() != null) entity.setVariety(dto.getVariety());
        if (dto.getPlantationDate() != null) entity.setPlantationDate(dto.getPlantationDate());
        if (dto.getExpectedHarvestDate() != null) entity.setExpectedHarvestDate(dto.getExpectedHarvestDate());
        if (dto.getActualHarvestDate() != null) entity.setActualHarvestDate(dto.getActualHarvestDate());
        if (dto.getStatus() != null) { try { entity.setStatus(Crop.CropStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getAreaHectares() != null) entity.setAreaHectares(dto.getAreaHectares());
        if (dto.getYieldExpected() != null) entity.setYieldExpected(dto.getYieldExpected());
        if (dto.getYieldActual() != null) entity.setYieldActual(dto.getYieldActual());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<CropDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(CropDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public CropDto activate(Long id) {
        Crop entity = find(id);
        entity.setIsActive(true);
        return CropDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public CropDto deactivate(Long id) {
        Crop entity = find(id);
        entity.setIsActive(false);
        return CropDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<CropDto> createBulk(java.util.List<CropDto> requests) {
        java.util.List<CropDto> results = new java.util.ArrayList<>();
        for (CropDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<CropDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(CropDto::fromEntity);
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
    public java.util.List<CropDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(CropDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<CropDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(CropDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Crop entity : repository.findAll()) {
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
    public CropDto duplicate(Long id) {
        Crop source = find(id);
        Crop copy = Crop.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return CropDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
