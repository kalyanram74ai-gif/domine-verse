package com.domainverse.service.impl.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.LawyerDto;
import com.domainverse.entity.legal.Lawyer;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.legal.LawyerRepository;
import com.domainverse.service.legal.LawyerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LawyerServiceImpl implements LawyerService {

    private final LawyerRepository repository;

    public LawyerServiceImpl(LawyerRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<LawyerDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(LawyerDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public LawyerDto getById(Long id) { return LawyerDto.fromEntity(find(id)); }

    @Override @Transactional
    public LawyerDto create(LawyerDto request) {
        Lawyer e = Lawyer.builder().build(); map(request, e); e.setIsActive(true);
        return LawyerDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public LawyerDto update(Long id, LawyerDto request) {
        Lawyer e = find(id); map(request, e); return LawyerDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Lawyer e = find(id); e.setIsActive(false); repository.save(e); }

    private Lawyer find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Lawyer", "id", id));
    }

    private void map(LawyerDto dto, Lawyer entity) {
        if (dto.getLawyerCode() != null) entity.setLawyerCode(dto.getLawyerCode());
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getSpecialization() != null) entity.setSpecialization(dto.getSpecialization());
        if (dto.getBarNumber() != null) entity.setBarNumber(dto.getBarNumber());
        if (dto.getStatus() != null) { try { entity.setStatus(Lawyer.LawyerStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getYearsExperience() != null) entity.setYearsExperience(dto.getYearsExperience());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<LawyerDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(LawyerDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public LawyerDto activate(Long id) {
        Lawyer entity = find(id);
        entity.setIsActive(true);
        return LawyerDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public LawyerDto deactivate(Long id) {
        Lawyer entity = find(id);
        entity.setIsActive(false);
        return LawyerDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<LawyerDto> createBulk(java.util.List<LawyerDto> requests) {
        java.util.List<LawyerDto> results = new java.util.ArrayList<>();
        for (LawyerDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<LawyerDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(LawyerDto::fromEntity);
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
    public java.util.List<LawyerDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(LawyerDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<LawyerDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(LawyerDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Lawyer entity : repository.findAll()) {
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
    public LawyerDto duplicate(Long id) {
        Lawyer source = find(id);
        Lawyer copy = Lawyer.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return LawyerDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
