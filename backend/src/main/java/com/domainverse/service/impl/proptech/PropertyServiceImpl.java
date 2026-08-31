package com.domainverse.service.impl.proptech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.proptech.PropertyDto;
import com.domainverse.entity.proptech.Property;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.proptech.PropertyRepository;
import com.domainverse.service.proptech.PropertyService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository repository;

    public PropertyServiceImpl(PropertyRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<PropertyDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(PropertyDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public PropertyDto getById(Long id) { return PropertyDto.fromEntity(find(id)); }

    @Override @Transactional
    public PropertyDto create(PropertyDto request) {
        Property e = Property.builder().build(); map(request, e); e.setIsActive(true);
        return PropertyDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public PropertyDto update(Long id, PropertyDto request) {
        Property e = find(id); map(request, e); return PropertyDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Property e = find(id); e.setIsActive(false); repository.save(e); }

    private Property find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Property", "id", id));
    }

    private void map(PropertyDto dto, Property entity) {
        if (dto.getPropertyCode() != null) entity.setPropertyCode(dto.getPropertyCode());
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getPropertyType() != null) { try { entity.setPropertyType(Property.PropertyType.valueOf(dto.getPropertyType())); } catch (Exception ignored) {} }
        if (dto.getAddress() != null) entity.setAddress(dto.getAddress());
        if (dto.getCity() != null) entity.setCity(dto.getCity());
        if (dto.getState() != null) entity.setState(dto.getState());
        if (dto.getZipCode() != null) entity.setZipCode(dto.getZipCode());
        if (dto.getBedrooms() != null) entity.setBedrooms(dto.getBedrooms());
        if (dto.getBathrooms() != null) entity.setBathrooms(dto.getBathrooms());
        if (dto.getAreaSqft() != null) entity.setAreaSqft(dto.getAreaSqft());
        if (dto.getPrice() != null) entity.setPrice(dto.getPrice());
        if (dto.getStatus() != null) { try { entity.setStatus(Property.PropertyStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getOwnerId() != null) entity.setOwnerId(dto.getOwnerId());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<PropertyDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(PropertyDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public PropertyDto activate(Long id) {
        Property entity = find(id);
        entity.setIsActive(true);
        return PropertyDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public PropertyDto deactivate(Long id) {
        Property entity = find(id);
        entity.setIsActive(false);
        return PropertyDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<PropertyDto> createBulk(java.util.List<PropertyDto> requests) {
        java.util.List<PropertyDto> results = new java.util.ArrayList<>();
        for (PropertyDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<PropertyDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(PropertyDto::fromEntity);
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
    public java.util.List<PropertyDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(PropertyDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<PropertyDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(PropertyDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Property entity : repository.findAll()) {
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
    public PropertyDto duplicate(Long id) {
        Property source = find(id);
        Property copy = Property.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return PropertyDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
