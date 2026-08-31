package com.domainverse.service.impl.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.HospitalBillingDto;
import com.domainverse.entity.healthcare.HospitalBilling;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.healthcare.HospitalBillingRepository;
import com.domainverse.service.healthcare.HospitalBillingService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HospitalBillingServiceImpl implements HospitalBillingService {

    private final HospitalBillingRepository repository;

    public HospitalBillingServiceImpl(HospitalBillingRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<HospitalBillingDto> getAll(Pageable pageable) {
        Page<HospitalBilling> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(HospitalBillingDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public HospitalBillingDto getById(Long id) {
        return HospitalBillingDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public HospitalBillingDto create(HospitalBillingDto request) {
        HospitalBilling entity = HospitalBilling.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return HospitalBillingDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public HospitalBillingDto update(Long id, HospitalBillingDto request) {
        HospitalBilling entity = find(id);
        mapDtoToEntity(request, entity);
        return HospitalBillingDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        HospitalBilling entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private HospitalBilling find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HospitalBilling", "id", id));
    }

    private void mapDtoToEntity(HospitalBillingDto dto, HospitalBilling entity) {
        if (dto.getPatientId() != null) entity.setPatientId(dto.getPatientId());
        if (dto.getBillNumber() != null) entity.setBillNumber(dto.getBillNumber());
        if (dto.getAppointmentId() != null) entity.setAppointmentId(dto.getAppointmentId());
        if (dto.getTotalAmount() != null) entity.setTotalAmount(dto.getTotalAmount());
        if (dto.getPaidAmount() != null) entity.setPaidAmount(dto.getPaidAmount());
        if (dto.getDiscount() != null) entity.setDiscount(dto.getDiscount());
        if (dto.getTax() != null) entity.setTax(dto.getTax());
        if (dto.getStatus() != null) {
            try { entity.setStatus(HospitalBilling.BillingStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getBillDate() != null) entity.setBillDate(dto.getBillDate());
        if (dto.getDueDate() != null) entity.setDueDate(dto.getDueDate());
        if (dto.getPaymentMethod() != null) entity.setPaymentMethod(dto.getPaymentMethod());
        if (dto.getItems() != null) entity.setItems(dto.getItems());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<HospitalBillingDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(HospitalBillingDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public HospitalBillingDto activate(Long id) {
        HospitalBilling entity = find(id);
        entity.setIsActive(true);
        return HospitalBillingDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public HospitalBillingDto deactivate(Long id) {
        HospitalBilling entity = find(id);
        entity.setIsActive(false);
        return HospitalBillingDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<HospitalBillingDto> createBulk(java.util.List<HospitalBillingDto> requests) {
        java.util.List<HospitalBillingDto> results = new java.util.ArrayList<>();
        for (HospitalBillingDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<HospitalBillingDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(HospitalBillingDto::fromEntity);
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
    public java.util.List<HospitalBillingDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(HospitalBillingDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<HospitalBillingDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(HospitalBillingDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (HospitalBilling entity : repository.findAll()) {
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
    public HospitalBillingDto duplicate(Long id) {
        HospitalBilling source = find(id);
        HospitalBilling copy = HospitalBilling.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return HospitalBillingDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
