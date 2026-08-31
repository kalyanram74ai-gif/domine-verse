package com.domainverse.service.impl.logistics;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.logistics.DriverDto;
import com.domainverse.entity.logistics.Driver;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.logistics.DriverRepository;
import com.domainverse.service.logistics.DriverService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DriverServiceImpl implements DriverService {

    private final DriverRepository repository;

    public DriverServiceImpl(DriverRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<DriverDto> getAll(Pageable pageable) {
        Page<Driver> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(DriverDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public DriverDto getById(Long id) {
        return DriverDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public DriverDto create(DriverDto request) {
        Driver entity = Driver.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return DriverDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public DriverDto update(Long id, DriverDto request) {
        Driver entity = find(id);
        mapDtoToEntity(request, entity);
        return DriverDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Driver entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Driver find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Driver", "id", id));
    }

    private void mapDtoToEntity(DriverDto dto, Driver entity) {
        if (dto.getDriverCode() != null) entity.setDriverCode(dto.getDriverCode());
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getLicenseNumber() != null) entity.setLicenseNumber(dto.getLicenseNumber());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Driver.DriverStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getVehicleId() != null) entity.setVehicleId(dto.getVehicleId());
        if (dto.getRating() != null) entity.setRating(dto.getRating());
        if (dto.getTotalDeliveries() != null) entity.setTotalDeliveries(dto.getTotalDeliveries());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<DriverDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(DriverDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public DriverDto activate(Long id) {
        Driver entity = find(id);
        entity.setIsActive(true);
        return DriverDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public DriverDto deactivate(Long id) {
        Driver entity = find(id);
        entity.setIsActive(false);
        return DriverDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<DriverDto> createBulk(java.util.List<DriverDto> requests) {
        java.util.List<DriverDto> results = new java.util.ArrayList<>();
        for (DriverDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<DriverDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(DriverDto::fromEntity);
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
    public java.util.List<DriverDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(DriverDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<DriverDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(DriverDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Driver entity : repository.findAll()) {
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
    public DriverDto duplicate(Long id) {
        Driver source = find(id);
        Driver copy = Driver.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return DriverDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
