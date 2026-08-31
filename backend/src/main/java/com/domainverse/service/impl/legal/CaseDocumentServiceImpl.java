package com.domainverse.service.impl.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.CaseDocumentDto;
import com.domainverse.entity.legal.CaseDocument;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.legal.CaseDocumentRepository;
import com.domainverse.service.legal.CaseDocumentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CaseDocumentServiceImpl implements CaseDocumentService {

    private final CaseDocumentRepository repository;

    public CaseDocumentServiceImpl(CaseDocumentRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<CaseDocumentDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(CaseDocumentDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public CaseDocumentDto getById(Long id) { return CaseDocumentDto.fromEntity(find(id)); }

    @Override @Transactional
    public CaseDocumentDto create(CaseDocumentDto request) {
        CaseDocument e = CaseDocument.builder().build(); map(request, e); e.setIsActive(true);
        return CaseDocumentDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public CaseDocumentDto update(Long id, CaseDocumentDto request) {
        CaseDocument e = find(id); map(request, e); return CaseDocumentDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { CaseDocument e = find(id); e.setIsActive(false); repository.save(e); }

    private CaseDocument find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("CaseDocument", "id", id));
    }

    private void map(CaseDocumentDto dto, CaseDocument entity) {
        if (dto.getCaseId() != null) entity.setCaseId(dto.getCaseId());
        if (dto.getDocumentName() != null) entity.setDocumentName(dto.getDocumentName());
        if (dto.getDocumentType() != null) entity.setDocumentType(dto.getDocumentType());
        if (dto.getFileUrl() != null) entity.setFileUrl(dto.getFileUrl());
        if (dto.getUploadedBy() != null) entity.setUploadedBy(dto.getUploadedBy());
        if (dto.getUploadedAt() != null) entity.setUploadedAt(dto.getUploadedAt());
        if (dto.getVersion() != null) entity.setVersion(dto.getVersion());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<CaseDocumentDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(CaseDocumentDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public CaseDocumentDto activate(Long id) {
        CaseDocument entity = find(id);
        entity.setIsActive(true);
        return CaseDocumentDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public CaseDocumentDto deactivate(Long id) {
        CaseDocument entity = find(id);
        entity.setIsActive(false);
        return CaseDocumentDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<CaseDocumentDto> createBulk(java.util.List<CaseDocumentDto> requests) {
        java.util.List<CaseDocumentDto> results = new java.util.ArrayList<>();
        for (CaseDocumentDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<CaseDocumentDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(CaseDocumentDto::fromEntity);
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
    public java.util.List<CaseDocumentDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(CaseDocumentDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<CaseDocumentDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(CaseDocumentDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (CaseDocument entity : repository.findAll()) {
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
    public CaseDocumentDto duplicate(Long id) {
        CaseDocument source = find(id);
        CaseDocument copy = CaseDocument.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return CaseDocumentDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
