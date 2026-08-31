package com.domainverse.service.impl.logistics;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.logistics.WarehouseDto;
import com.domainverse.entity.logistics.Warehouse;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.logistics.WarehouseRepository;
import com.domainverse.service.logistics.WarehouseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository repository;

    public WarehouseServiceImpl(WarehouseRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<WarehouseDto> getAll(Pageable pageable) {
        Page<Warehouse> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(WarehouseDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public WarehouseDto getById(Long id) {
        return WarehouseDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public WarehouseDto create(WarehouseDto request) {
        Warehouse entity = Warehouse.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return WarehouseDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public WarehouseDto update(Long id, WarehouseDto request) {
        Warehouse entity = find(id);
        mapDtoToEntity(request, entity);
        return WarehouseDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Warehouse entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Warehouse find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse", "id", id));
    }

    private void mapDtoToEntity(WarehouseDto dto, Warehouse entity) {
        if (dto.getWarehouseCode() != null) entity.setWarehouseCode(dto.getWarehouseCode());
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getAddress() != null) entity.setAddress(dto.getAddress());
        if (dto.getCity() != null) entity.setCity(dto.getCity());
        if (dto.getCapacity() != null) entity.setCapacity(dto.getCapacity());
        if (dto.getCurrentOccupancy() != null) entity.setCurrentOccupancy(dto.getCurrentOccupancy());
        if (dto.getManagerId() != null) entity.setManagerId(dto.getManagerId());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Warehouse.WarehouseStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<WarehouseDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(WarehouseDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public WarehouseDto activate(Long id) {
        Warehouse entity = find(id);
        entity.setIsActive(true);
        return WarehouseDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public WarehouseDto deactivate(Long id) {
        Warehouse entity = find(id);
        entity.setIsActive(false);
        return WarehouseDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<WarehouseDto> createBulk(java.util.List<WarehouseDto> requests) {
        java.util.List<WarehouseDto> results = new java.util.ArrayList<>();
        for (WarehouseDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<WarehouseDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(WarehouseDto::fromEntity);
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
    public java.util.List<WarehouseDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(WarehouseDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<WarehouseDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(WarehouseDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Warehouse entity : repository.findAll()) {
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
    public WarehouseDto duplicate(Long id) {
        Warehouse source = find(id);
        Warehouse copy = Warehouse.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return WarehouseDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
