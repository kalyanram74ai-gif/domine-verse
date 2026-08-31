package com.domainverse.service.impl.cybersecurity;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.SecurityLogDto;
import com.domainverse.entity.cybersecurity.SecurityLog;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.cybersecurity.SecurityLogRepository;
import com.domainverse.service.cybersecurity.SecurityLogService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SecurityLogServiceImpl implements SecurityLogService {

    private final SecurityLogRepository repository;

    public SecurityLogServiceImpl(SecurityLogRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<SecurityLogDto> getAll(Pageable pageable) {
        Page<SecurityLog> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(SecurityLogDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public SecurityLogDto getById(Long id) {
        return SecurityLogDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public SecurityLogDto create(SecurityLogDto request) {
        SecurityLog entity = SecurityLog.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return SecurityLogDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public SecurityLogDto update(Long id, SecurityLogDto request) {
        SecurityLog entity = find(id);
        mapDtoToEntity(request, entity);
        return SecurityLogDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        SecurityLog entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private SecurityLog find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SecurityLog", "id", id));
    }

    private void mapDtoToEntity(SecurityLogDto dto, SecurityLog entity) {
        if (dto.getLogLevel() != null) entity.setLogLevel(dto.getLogLevel());
        if (dto.getEventType() != null) entity.setEventType(dto.getEventType());
        if (dto.getSourceIp() != null) entity.setSourceIp(dto.getSourceIp());
        if (dto.getUserId() != null) entity.setUserId(dto.getUserId());
        if (dto.getUsername() != null) entity.setUsername(dto.getUsername());
        if (dto.getAction() != null) entity.setAction(dto.getAction());
        if (dto.getResource() != null) entity.setResource(dto.getResource());
        if (dto.getOutcome() != null) entity.setOutcome(dto.getOutcome());
        if (dto.getDetails() != null) entity.setDetails(dto.getDetails());
        if (dto.getUserAgent() != null) entity.setUserAgent(dto.getUserAgent());
        if (dto.getSessionId() != null) entity.setSessionId(dto.getSessionId());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<SecurityLogDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(SecurityLogDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public SecurityLogDto activate(Long id) {
        SecurityLog entity = find(id);
        entity.setIsActive(true);
        return SecurityLogDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public SecurityLogDto deactivate(Long id) {
        SecurityLog entity = find(id);
        entity.setIsActive(false);
        return SecurityLogDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<SecurityLogDto> createBulk(java.util.List<SecurityLogDto> requests) {
        java.util.List<SecurityLogDto> results = new java.util.ArrayList<>();
        for (SecurityLogDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<SecurityLogDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(SecurityLogDto::fromEntity);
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
    public java.util.List<SecurityLogDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(SecurityLogDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<SecurityLogDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(SecurityLogDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (SecurityLog entity : repository.findAll()) {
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
    public SecurityLogDto duplicate(Long id) {
        SecurityLog source = find(id);
        SecurityLog copy = SecurityLog.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return SecurityLogDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
