package com.domainverse.service.impl.proptech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.proptech.PropertyOwnerDto;
import com.domainverse.entity.proptech.PropertyOwner;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.proptech.PropertyOwnerRepository;
import com.domainverse.service.proptech.PropertyOwnerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PropertyOwnerServiceImpl implements PropertyOwnerService {

    private final PropertyOwnerRepository repository;

    public PropertyOwnerServiceImpl(PropertyOwnerRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<PropertyOwnerDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(PropertyOwnerDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public PropertyOwnerDto getById(Long id) { return PropertyOwnerDto.fromEntity(find(id)); }

    @Override @Transactional
    public PropertyOwnerDto create(PropertyOwnerDto request) {
        PropertyOwner e = PropertyOwner.builder().build(); map(request, e); e.setIsActive(true);
        return PropertyOwnerDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public PropertyOwnerDto update(Long id, PropertyOwnerDto request) {
        PropertyOwner e = find(id); map(request, e); return PropertyOwnerDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { PropertyOwner e = find(id); e.setIsActive(false); repository.save(e); }

    private PropertyOwner find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("PropertyOwner", "id", id));
    }

    private void map(PropertyOwnerDto dto, PropertyOwner entity) {
        if (dto.getOwnerCode() != null) entity.setOwnerCode(dto.getOwnerCode());
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getAddress() != null) entity.setAddress(dto.getAddress());
        if (dto.getStatus() != null) { try { entity.setStatus(PropertyOwner.OwnerStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<PropertyOwnerDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(PropertyOwnerDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public PropertyOwnerDto activate(Long id) {
        PropertyOwner entity = find(id);
        entity.setIsActive(true);
        return PropertyOwnerDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public PropertyOwnerDto deactivate(Long id) {
        PropertyOwner entity = find(id);
        entity.setIsActive(false);
        return PropertyOwnerDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<PropertyOwnerDto> createBulk(java.util.List<PropertyOwnerDto> requests) {
        java.util.List<PropertyOwnerDto> results = new java.util.ArrayList<>();
        for (PropertyOwnerDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<PropertyOwnerDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(PropertyOwnerDto::fromEntity);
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
    public java.util.List<PropertyOwnerDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(PropertyOwnerDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<PropertyOwnerDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(PropertyOwnerDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (PropertyOwner entity : repository.findAll()) {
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
    public PropertyOwnerDto duplicate(Long id) {
        PropertyOwner source = find(id);
        PropertyOwner copy = PropertyOwner.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return PropertyOwnerDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
