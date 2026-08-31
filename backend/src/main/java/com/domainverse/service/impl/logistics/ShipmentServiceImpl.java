package com.domainverse.service.impl.logistics;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.logistics.ShipmentDto;
import com.domainverse.entity.logistics.Shipment;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.logistics.ShipmentRepository;
import com.domainverse.service.logistics.ShipmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository repository;

    public ShipmentServiceImpl(ShipmentRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ShipmentDto> getAll(Pageable pageable) {
        Page<Shipment> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(ShipmentDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public ShipmentDto getById(Long id) {
        return ShipmentDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public ShipmentDto create(ShipmentDto request) {
        Shipment entity = Shipment.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return ShipmentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public ShipmentDto update(Long id, ShipmentDto request) {
        Shipment entity = find(id);
        mapDtoToEntity(request, entity);
        return ShipmentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Shipment entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Shipment find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment", "id", id));
    }

    private void mapDtoToEntity(ShipmentDto dto, Shipment entity) {
        if (dto.getTrackingNumber() != null) entity.setTrackingNumber(dto.getTrackingNumber());
        if (dto.getOrderId() != null) entity.setOrderId(dto.getOrderId());
        if (dto.getSenderName() != null) entity.setSenderName(dto.getSenderName());
        if (dto.getSenderAddress() != null) entity.setSenderAddress(dto.getSenderAddress());
        if (dto.getReceiverName() != null) entity.setReceiverName(dto.getReceiverName());
        if (dto.getReceiverAddress() != null) entity.setReceiverAddress(dto.getReceiverAddress());
        if (dto.getReceiverPhone() != null) entity.setReceiverPhone(dto.getReceiverPhone());
        if (dto.getWeight() != null) entity.setWeight(dto.getWeight());
        if (dto.getDimensions() != null) entity.setDimensions(dto.getDimensions());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Shipment.ShipmentStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getPriority() != null) entity.setPriority(dto.getPriority());
        if (dto.getEstimatedDelivery() != null) entity.setEstimatedDelivery(dto.getEstimatedDelivery());
        if (dto.getActualDelivery() != null) entity.setActualDelivery(dto.getActualDelivery());
        if (dto.getVehicleId() != null) entity.setVehicleId(dto.getVehicleId());
        if (dto.getDriverId() != null) entity.setDriverId(dto.getDriverId());
        if (dto.getWarehouseId() != null) entity.setWarehouseId(dto.getWarehouseId());
        if (dto.getShippingCost() != null) entity.setShippingCost(dto.getShippingCost());
        if (dto.getNotes() != null) entity.setNotes(dto.getNotes());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<ShipmentDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(ShipmentDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public ShipmentDto activate(Long id) {
        Shipment entity = find(id);
        entity.setIsActive(true);
        return ShipmentDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public ShipmentDto deactivate(Long id) {
        Shipment entity = find(id);
        entity.setIsActive(false);
        return ShipmentDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<ShipmentDto> createBulk(java.util.List<ShipmentDto> requests) {
        java.util.List<ShipmentDto> results = new java.util.ArrayList<>();
        for (ShipmentDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<ShipmentDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(ShipmentDto::fromEntity);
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
    public java.util.List<ShipmentDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(ShipmentDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<ShipmentDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(ShipmentDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Shipment entity : repository.findAll()) {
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
    public ShipmentDto duplicate(Long id) {
        Shipment source = find(id);
        Shipment copy = Shipment.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return ShipmentDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
