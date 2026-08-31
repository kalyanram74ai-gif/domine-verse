package com.domainverse.service.impl.insurance;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.insurance.PremiumDto;
import com.domainverse.entity.insurance.Premium;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.insurance.PremiumRepository;
import com.domainverse.service.insurance.PremiumService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PremiumServiceImpl implements PremiumService {

    private final PremiumRepository repository;

    public PremiumServiceImpl(PremiumRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<PremiumDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(PremiumDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public PremiumDto getById(Long id) { return PremiumDto.fromEntity(find(id)); }

    @Override @Transactional
    public PremiumDto create(PremiumDto request) {
        Premium e = Premium.builder().build(); map(request, e); e.setIsActive(true);
        return PremiumDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public PremiumDto update(Long id, PremiumDto request) {
        Premium e = find(id); map(request, e); return PremiumDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Premium e = find(id); e.setIsActive(false); repository.save(e); }

    private Premium find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Premium", "id", id));
    }

    private void map(PremiumDto dto, Premium entity) {
        if (dto.getPolicyId() != null) entity.setPolicyId(dto.getPolicyId());
        if (dto.getAmount() != null) entity.setAmount(dto.getAmount());
        if (dto.getDueDate() != null) entity.setDueDate(dto.getDueDate());
        if (dto.getPaidDate() != null) entity.setPaidDate(dto.getPaidDate());
        if (dto.getStatus() != null) { try { entity.setStatus(Premium.PremiumStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getPaymentMethod() != null) entity.setPaymentMethod(dto.getPaymentMethod());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<PremiumDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(PremiumDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public PremiumDto activate(Long id) {
        Premium entity = find(id);
        entity.setIsActive(true);
        return PremiumDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public PremiumDto deactivate(Long id) {
        Premium entity = find(id);
        entity.setIsActive(false);
        return PremiumDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<PremiumDto> createBulk(java.util.List<PremiumDto> requests) {
        java.util.List<PremiumDto> results = new java.util.ArrayList<>();
        for (PremiumDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<PremiumDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(PremiumDto::fromEntity);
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
    public java.util.List<PremiumDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(PremiumDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<PremiumDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(PremiumDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Premium entity : repository.findAll()) {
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
    public PremiumDto duplicate(Long id) {
        Premium source = find(id);
        Premium copy = Premium.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return PremiumDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
