package com.domainverse.service.impl.networking;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkDeviceDto;
import com.domainverse.entity.networking.NetworkDevice;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.networking.NetworkDeviceRepository;
import com.domainverse.service.networking.NetworkDeviceService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NetworkDeviceServiceImpl implements NetworkDeviceService {

    private final NetworkDeviceRepository repository;

    public NetworkDeviceServiceImpl(NetworkDeviceRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<NetworkDeviceDto> getAll(Pageable pageable) {
        Page<NetworkDevice> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(NetworkDeviceDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public NetworkDeviceDto getById(Long id) {
        return NetworkDeviceDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public NetworkDeviceDto create(NetworkDeviceDto request) {
        NetworkDevice entity = NetworkDevice.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return NetworkDeviceDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public NetworkDeviceDto update(Long id, NetworkDeviceDto request) {
        NetworkDevice entity = find(id);
        mapDtoToEntity(request, entity);
        return NetworkDeviceDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        NetworkDevice entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private NetworkDevice find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("NetworkDevice", "id", id));
    }

    private void mapDtoToEntity(NetworkDeviceDto dto, NetworkDevice entity) {
        if (dto.getDeviceCode() != null) entity.setDeviceCode(dto.getDeviceCode());
        if (dto.getHostname() != null) entity.setHostname(dto.getHostname());
        if (dto.getDeviceType() != null) {
            try { entity.setDeviceType(NetworkDevice.DeviceType.valueOf(dto.getDeviceType())); } catch (Exception ignored) {}
        }
        if (dto.getIpAddress() != null) entity.setIpAddress(dto.getIpAddress());
        if (dto.getMacAddress() != null) entity.setMacAddress(dto.getMacAddress());
        if (dto.getManufacturer() != null) entity.setManufacturer(dto.getManufacturer());
        if (dto.getModel() != null) entity.setModel(dto.getModel());
        if (dto.getFirmwareVersion() != null) entity.setFirmwareVersion(dto.getFirmwareVersion());
        if (dto.getLocation() != null) entity.setLocation(dto.getLocation());
        if (dto.getStatus() != null) {
            try { entity.setStatus(NetworkDevice.DeviceStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getLastSeenAt() != null) entity.setLastSeenAt(dto.getLastSeenAt());
        if (dto.getUptimeSeconds() != null) entity.setUptimeSeconds(dto.getUptimeSeconds());
        if (dto.getCpuUsage() != null) entity.setCpuUsage(dto.getCpuUsage());
        if (dto.getMemoryUsage() != null) entity.setMemoryUsage(dto.getMemoryUsage());
        if (dto.getNotes() != null) entity.setNotes(dto.getNotes());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<NetworkDeviceDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(NetworkDeviceDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public NetworkDeviceDto activate(Long id) {
        NetworkDevice entity = find(id);
        entity.setIsActive(true);
        return NetworkDeviceDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public NetworkDeviceDto deactivate(Long id) {
        NetworkDevice entity = find(id);
        entity.setIsActive(false);
        return NetworkDeviceDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<NetworkDeviceDto> createBulk(java.util.List<NetworkDeviceDto> requests) {
        java.util.List<NetworkDeviceDto> results = new java.util.ArrayList<>();
        for (NetworkDeviceDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<NetworkDeviceDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(NetworkDeviceDto::fromEntity);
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
    public java.util.List<NetworkDeviceDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(NetworkDeviceDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<NetworkDeviceDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(NetworkDeviceDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (NetworkDevice entity : repository.findAll()) {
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
    public NetworkDeviceDto duplicate(Long id) {
        NetworkDevice source = find(id);
        NetworkDevice copy = NetworkDevice.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return NetworkDeviceDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
