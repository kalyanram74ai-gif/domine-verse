package com.domainverse.service.impl.insurance;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.insurance.InsuranceCustomerDto;
import com.domainverse.entity.insurance.InsuranceCustomer;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.insurance.InsuranceCustomerRepository;
import com.domainverse.service.insurance.InsuranceCustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InsuranceCustomerServiceImpl implements InsuranceCustomerService {

    private final InsuranceCustomerRepository repository;

    public InsuranceCustomerServiceImpl(InsuranceCustomerRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<InsuranceCustomerDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(InsuranceCustomerDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public InsuranceCustomerDto getById(Long id) { return InsuranceCustomerDto.fromEntity(find(id)); }

    @Override @Transactional
    public InsuranceCustomerDto create(InsuranceCustomerDto request) {
        InsuranceCustomer e = InsuranceCustomer.builder().build(); map(request, e); e.setIsActive(true);
        return InsuranceCustomerDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public InsuranceCustomerDto update(Long id, InsuranceCustomerDto request) {
        InsuranceCustomer e = find(id); map(request, e); return InsuranceCustomerDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { InsuranceCustomer e = find(id); e.setIsActive(false); repository.save(e); }

    private InsuranceCustomer find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("InsuranceCustomer", "id", id));
    }

    private void map(InsuranceCustomerDto dto, InsuranceCustomer entity) {
        if (dto.getCustomerCode() != null) entity.setCustomerCode(dto.getCustomerCode());
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getDateOfBirth() != null) entity.setDateOfBirth(dto.getDateOfBirth());
        if (dto.getAddress() != null) entity.setAddress(dto.getAddress());
        if (dto.getStatus() != null) { try { entity.setStatus(InsuranceCustomer.CustomerStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<InsuranceCustomerDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(InsuranceCustomerDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public InsuranceCustomerDto activate(Long id) {
        InsuranceCustomer entity = find(id);
        entity.setIsActive(true);
        return InsuranceCustomerDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public InsuranceCustomerDto deactivate(Long id) {
        InsuranceCustomer entity = find(id);
        entity.setIsActive(false);
        return InsuranceCustomerDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<InsuranceCustomerDto> createBulk(java.util.List<InsuranceCustomerDto> requests) {
        java.util.List<InsuranceCustomerDto> results = new java.util.ArrayList<>();
        for (InsuranceCustomerDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<InsuranceCustomerDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(InsuranceCustomerDto::fromEntity);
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
    public java.util.List<InsuranceCustomerDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(InsuranceCustomerDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<InsuranceCustomerDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(InsuranceCustomerDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (InsuranceCustomer entity : repository.findAll()) {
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
    public InsuranceCustomerDto duplicate(Long id) {
        InsuranceCustomer source = find(id);
        InsuranceCustomer copy = InsuranceCustomer.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return InsuranceCustomerDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
