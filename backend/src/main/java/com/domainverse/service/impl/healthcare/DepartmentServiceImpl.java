package com.domainverse.service.impl.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.DepartmentDto;
import com.domainverse.entity.healthcare.Department;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.healthcare.DepartmentRepository;
import com.domainverse.service.healthcare.DepartmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentServiceImpl(DepartmentRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<DepartmentDto> getAll(Pageable pageable) {
        Page<Department> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(DepartmentDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentDto getById(Long id) {
        return DepartmentDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public DepartmentDto create(DepartmentDto request) {
        Department entity = Department.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return DepartmentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public DepartmentDto update(Long id, DepartmentDto request) {
        Department entity = find(id);
        mapDtoToEntity(request, entity);
        return DepartmentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Department entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Department find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department", "id", id));
    }

    private void mapDtoToEntity(DepartmentDto dto, Department entity) {
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getCode() != null) entity.setCode(dto.getCode());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getHeadDoctorId() != null) entity.setHeadDoctorId(dto.getHeadDoctorId());
        if (dto.getLocation() != null) entity.setLocation(dto.getLocation());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getBedCapacity() != null) entity.setBedCapacity(dto.getBedCapacity());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Department.DepartmentStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<DepartmentDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(DepartmentDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public DepartmentDto activate(Long id) {
        Department entity = find(id);
        entity.setIsActive(true);
        return DepartmentDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public DepartmentDto deactivate(Long id) {
        Department entity = find(id);
        entity.setIsActive(false);
        return DepartmentDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<DepartmentDto> createBulk(java.util.List<DepartmentDto> requests) {
        java.util.List<DepartmentDto> results = new java.util.ArrayList<>();
        for (DepartmentDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<DepartmentDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(DepartmentDto::fromEntity);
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
    public java.util.List<DepartmentDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(DepartmentDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<DepartmentDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(DepartmentDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Department entity : repository.findAll()) {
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
    public DepartmentDto duplicate(Long id) {
        Department source = find(id);
        Department copy = Department.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return DepartmentDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
