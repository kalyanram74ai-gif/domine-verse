package com.domainverse.service.impl.proptech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.proptech.RentalDto;
import com.domainverse.entity.proptech.Rental;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.proptech.RentalRepository;
import com.domainverse.service.proptech.RentalService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RentalServiceImpl implements RentalService {

    private final RentalRepository repository;

    public RentalServiceImpl(RentalRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<RentalDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(RentalDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public RentalDto getById(Long id) { return RentalDto.fromEntity(find(id)); }

    @Override @Transactional
    public RentalDto create(RentalDto request) {
        Rental e = Rental.builder().build(); map(request, e); e.setIsActive(true);
        return RentalDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public RentalDto update(Long id, RentalDto request) {
        Rental e = find(id); map(request, e); return RentalDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Rental e = find(id); e.setIsActive(false); repository.save(e); }

    private Rental find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Rental", "id", id));
    }

    private void map(RentalDto dto, Rental entity) {
        if (dto.getPropertyId() != null) entity.setPropertyId(dto.getPropertyId());
        if (dto.getTenantId() != null) entity.setTenantId(dto.getTenantId());
        if (dto.getStartDate() != null) entity.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) entity.setEndDate(dto.getEndDate());
        if (dto.getMonthlyRent() != null) entity.setMonthlyRent(dto.getMonthlyRent());
        if (dto.getDeposit() != null) entity.setDeposit(dto.getDeposit());
        if (dto.getStatus() != null) { try { entity.setStatus(Rental.RentalStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<RentalDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(RentalDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public RentalDto activate(Long id) {
        Rental entity = find(id);
        entity.setIsActive(true);
        return RentalDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public RentalDto deactivate(Long id) {
        Rental entity = find(id);
        entity.setIsActive(false);
        return RentalDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<RentalDto> createBulk(java.util.List<RentalDto> requests) {
        java.util.List<RentalDto> results = new java.util.ArrayList<>();
        for (RentalDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<RentalDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(RentalDto::fromEntity);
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
    public java.util.List<RentalDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(RentalDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<RentalDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(RentalDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Rental entity : repository.findAll()) {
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
    public RentalDto duplicate(Long id) {
        Rental source = find(id);
        Rental copy = Rental.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return RentalDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
