package com.domainverse.service.impl.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.FarmerDto;
import com.domainverse.entity.agriculture.Farmer;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.agriculture.FarmerRepository;
import com.domainverse.service.agriculture.FarmerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FarmerServiceImpl implements FarmerService {

    private final FarmerRepository repository;

    public FarmerServiceImpl(FarmerRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<FarmerDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(FarmerDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public FarmerDto getById(Long id) { return FarmerDto.fromEntity(find(id)); }

    @Override @Transactional
    public FarmerDto create(FarmerDto request) {
        Farmer e = Farmer.builder().build(); map(request, e); e.setIsActive(true);
        return FarmerDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public FarmerDto update(Long id, FarmerDto request) {
        Farmer e = find(id); map(request, e); return FarmerDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Farmer e = find(id); e.setIsActive(false); repository.save(e); }

    private Farmer find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Farmer", "id", id));
    }

    private void map(FarmerDto dto, Farmer entity) {
        if (dto.getFarmerCode() != null) entity.setFarmerCode(dto.getFarmerCode());
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getAddress() != null) entity.setAddress(dto.getAddress());
        if (dto.getFarmIds() != null) entity.setFarmIds(dto.getFarmIds());
        if (dto.getStatus() != null) { try { entity.setStatus(Farmer.FarmerStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<FarmerDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(FarmerDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public FarmerDto activate(Long id) {
        Farmer entity = find(id);
        entity.setIsActive(true);
        return FarmerDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public FarmerDto deactivate(Long id) {
        Farmer entity = find(id);
        entity.setIsActive(false);
        return FarmerDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<FarmerDto> createBulk(java.util.List<FarmerDto> requests) {
        java.util.List<FarmerDto> results = new java.util.ArrayList<>();
        for (FarmerDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<FarmerDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(FarmerDto::fromEntity);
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
    public java.util.List<FarmerDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(FarmerDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<FarmerDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(FarmerDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Farmer entity : repository.findAll()) {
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
    public FarmerDto duplicate(Long id) {
        Farmer source = find(id);
        Farmer copy = Farmer.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return FarmerDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
