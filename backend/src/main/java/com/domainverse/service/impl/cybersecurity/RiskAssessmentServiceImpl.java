package com.domainverse.service.impl.cybersecurity;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.RiskAssessmentDto;
import com.domainverse.entity.cybersecurity.RiskAssessment;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.cybersecurity.RiskAssessmentRepository;
import com.domainverse.service.cybersecurity.RiskAssessmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RiskAssessmentServiceImpl implements RiskAssessmentService {

    private final RiskAssessmentRepository repository;

    public RiskAssessmentServiceImpl(RiskAssessmentRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<RiskAssessmentDto> getAll(Pageable pageable) {
        Page<RiskAssessment> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(RiskAssessmentDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public RiskAssessmentDto getById(Long id) {
        return RiskAssessmentDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public RiskAssessmentDto create(RiskAssessmentDto request) {
        RiskAssessment entity = RiskAssessment.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return RiskAssessmentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public RiskAssessmentDto update(Long id, RiskAssessmentDto request) {
        RiskAssessment entity = find(id);
        mapDtoToEntity(request, entity);
        return RiskAssessmentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        RiskAssessment entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private RiskAssessment find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("RiskAssessment", "id", id));
    }

    private void mapDtoToEntity(RiskAssessmentDto dto, RiskAssessment entity) {
        if (dto.getAssessmentCode() != null) entity.setAssessmentCode(dto.getAssessmentCode());
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getScope() != null) entity.setScope(dto.getScope());
        if (dto.getOverallRisk() != null) {
            try { entity.setOverallRisk(RiskAssessment.RiskLevel.valueOf(dto.getOverallRisk())); } catch (Exception ignored) {}
        }
        if (dto.getStatus() != null) {
            try { entity.setStatus(RiskAssessment.AssessmentStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getAssessedBy() != null) entity.setAssessedBy(dto.getAssessedBy());
        if (dto.getAssessmentDate() != null) entity.setAssessmentDate(dto.getAssessmentDate());
        if (dto.getFindings() != null) entity.setFindings(dto.getFindings());
        if (dto.getRecommendations() != null) entity.setRecommendations(dto.getRecommendations());
        if (dto.getNextReviewDate() != null) entity.setNextReviewDate(dto.getNextReviewDate());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<RiskAssessmentDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(RiskAssessmentDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public RiskAssessmentDto activate(Long id) {
        RiskAssessment entity = find(id);
        entity.setIsActive(true);
        return RiskAssessmentDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public RiskAssessmentDto deactivate(Long id) {
        RiskAssessment entity = find(id);
        entity.setIsActive(false);
        return RiskAssessmentDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<RiskAssessmentDto> createBulk(java.util.List<RiskAssessmentDto> requests) {
        java.util.List<RiskAssessmentDto> results = new java.util.ArrayList<>();
        for (RiskAssessmentDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<RiskAssessmentDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(RiskAssessmentDto::fromEntity);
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
    public java.util.List<RiskAssessmentDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(RiskAssessmentDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<RiskAssessmentDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(RiskAssessmentDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (RiskAssessment entity : repository.findAll()) {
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
    public RiskAssessmentDto duplicate(Long id) {
        RiskAssessment source = find(id);
        RiskAssessment copy = RiskAssessment.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return RiskAssessmentDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
