package com.domainverse.service.impl.logistics;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.logistics.RouteDto;
import com.domainverse.entity.logistics.Route;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.logistics.RouteRepository;
import com.domainverse.service.logistics.RouteService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RouteServiceImpl implements RouteService {

    private final RouteRepository repository;

    public RouteServiceImpl(RouteRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<RouteDto> getAll(Pageable pageable) {
        Page<Route> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(RouteDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public RouteDto getById(Long id) {
        return RouteDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public RouteDto create(RouteDto request) {
        Route entity = Route.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return RouteDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public RouteDto update(Long id, RouteDto request) {
        Route entity = find(id);
        mapDtoToEntity(request, entity);
        return RouteDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Route entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Route find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Route", "id", id));
    }

    private void mapDtoToEntity(RouteDto dto, Route entity) {
        if (dto.getRouteCode() != null) entity.setRouteCode(dto.getRouteCode());
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getOrigin() != null) entity.setOrigin(dto.getOrigin());
        if (dto.getDestination() != null) entity.setDestination(dto.getDestination());
        if (dto.getDistanceKm() != null) entity.setDistanceKm(dto.getDistanceKm());
        if (dto.getEstimatedHours() != null) entity.setEstimatedHours(dto.getEstimatedHours());
        if (dto.getWaypoints() != null) entity.setWaypoints(dto.getWaypoints());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Route.RouteStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<RouteDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(RouteDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public RouteDto activate(Long id) {
        Route entity = find(id);
        entity.setIsActive(true);
        return RouteDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public RouteDto deactivate(Long id) {
        Route entity = find(id);
        entity.setIsActive(false);
        return RouteDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<RouteDto> createBulk(java.util.List<RouteDto> requests) {
        java.util.List<RouteDto> results = new java.util.ArrayList<>();
        for (RouteDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<RouteDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(RouteDto::fromEntity);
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
    public java.util.List<RouteDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(RouteDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<RouteDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(RouteDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Route entity : repository.findAll()) {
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
    public RouteDto duplicate(Long id) {
        Route source = find(id);
        Route copy = Route.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return RouteDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
