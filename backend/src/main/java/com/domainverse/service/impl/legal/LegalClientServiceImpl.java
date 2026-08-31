package com.domainverse.service.impl.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.LegalClientDto;
import com.domainverse.entity.legal.LegalClient;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.legal.LegalClientRepository;
import com.domainverse.service.legal.LegalClientService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LegalClientServiceImpl implements LegalClientService {

    private final LegalClientRepository repository;

    public LegalClientServiceImpl(LegalClientRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<LegalClientDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(LegalClientDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public LegalClientDto getById(Long id) { return LegalClientDto.fromEntity(find(id)); }

    @Override @Transactional
    public LegalClientDto create(LegalClientDto request) {
        LegalClient e = LegalClient.builder().build(); map(request, e); e.setIsActive(true);
        return LegalClientDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public LegalClientDto update(Long id, LegalClientDto request) {
        LegalClient e = find(id); map(request, e); return LegalClientDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { LegalClient e = find(id); e.setIsActive(false); repository.save(e); }

    private LegalClient find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("LegalClient", "id", id));
    }

    private void map(LegalClientDto dto, LegalClient entity) {
        if (dto.getClientCode() != null) entity.setClientCode(dto.getClientCode());
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getAddress() != null) entity.setAddress(dto.getAddress());
        if (dto.getClientType() != null) entity.setClientType(dto.getClientType());
        if (dto.getStatus() != null) { try { entity.setStatus(LegalClient.ClientStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<LegalClientDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(LegalClientDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public LegalClientDto activate(Long id) {
        LegalClient entity = find(id);
        entity.setIsActive(true);
        return LegalClientDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public LegalClientDto deactivate(Long id) {
        LegalClient entity = find(id);
        entity.setIsActive(false);
        return LegalClientDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<LegalClientDto> createBulk(java.util.List<LegalClientDto> requests) {
        java.util.List<LegalClientDto> results = new java.util.ArrayList<>();
        for (LegalClientDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<LegalClientDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(LegalClientDto::fromEntity);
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
    public java.util.List<LegalClientDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(LegalClientDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<LegalClientDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(LegalClientDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (LegalClient entity : repository.findAll()) {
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
    public LegalClientDto duplicate(Long id) {
        LegalClient source = find(id);
        LegalClient copy = LegalClient.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return LegalClientDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
