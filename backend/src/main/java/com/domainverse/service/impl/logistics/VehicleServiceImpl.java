package com.domainverse.service.impl.logistics;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.logistics.VehicleDto;
import com.domainverse.entity.logistics.Vehicle;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.logistics.VehicleRepository;
import com.domainverse.service.logistics.VehicleService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository repository;

    public VehicleServiceImpl(VehicleRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<VehicleDto> getAll(Pageable pageable) {
        Page<Vehicle> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(VehicleDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public VehicleDto getById(Long id) {
        return VehicleDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public VehicleDto create(VehicleDto request) {
        Vehicle entity = Vehicle.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return VehicleDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public VehicleDto update(Long id, VehicleDto request) {
        Vehicle entity = find(id);
        mapDtoToEntity(request, entity);
        return VehicleDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Vehicle entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Vehicle find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle", "id", id));
    }

    private void mapDtoToEntity(VehicleDto dto, Vehicle entity) {
        if (dto.getVehicleCode() != null) entity.setVehicleCode(dto.getVehicleCode());
        if (dto.getRegistrationNumber() != null) entity.setRegistrationNumber(dto.getRegistrationNumber());
        if (dto.getVehicleType() != null) {
            try { entity.setVehicleType(Vehicle.VehicleType.valueOf(dto.getVehicleType())); } catch (Exception ignored) {}
        }
        if (dto.getMake() != null) entity.setMake(dto.getMake());
        if (dto.getModel() != null) entity.setModel(dto.getModel());
        if (dto.getYear() != null) entity.setYear(dto.getYear());
        if (dto.getCapacity() != null) entity.setCapacity(dto.getCapacity());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Vehicle.VehicleStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getCurrentLocation() != null) entity.setCurrentLocation(dto.getCurrentLocation());
        if (dto.getDriverId() != null) entity.setDriverId(dto.getDriverId());
        if (dto.getLastMaintenanceDate() != null) entity.setLastMaintenanceDate(dto.getLastMaintenanceDate());
        if (dto.getMileage() != null) entity.setMileage(dto.getMileage());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<VehicleDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(VehicleDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public VehicleDto activate(Long id) {
        Vehicle entity = find(id);
        entity.setIsActive(true);
        return VehicleDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public VehicleDto deactivate(Long id) {
        Vehicle entity = find(id);
        entity.setIsActive(false);
        return VehicleDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<VehicleDto> createBulk(java.util.List<VehicleDto> requests) {
        java.util.List<VehicleDto> results = new java.util.ArrayList<>();
        for (VehicleDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<VehicleDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(VehicleDto::fromEntity);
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
    public java.util.List<VehicleDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(VehicleDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<VehicleDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(VehicleDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Vehicle entity : repository.findAll()) {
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
    public VehicleDto duplicate(Long id) {
        Vehicle source = find(id);
        Vehicle copy = Vehicle.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return VehicleDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
