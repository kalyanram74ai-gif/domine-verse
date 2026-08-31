package com.domainverse.service.impl;

import com.domainverse.dto.RoleDto;
import com.domainverse.entity.Role;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.RoleRepository;
import com.domainverse.service.RoleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleDto> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(RoleDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public RoleDto getRoleById(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role", "id", id));
        return RoleDto.fromEntity(role);
    }

    @Override
    @Transactional(readOnly = true)
    public RoleDto getRoleByName(String name) {
        Role role = roleRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Role", "name", name));
        return RoleDto.fromEntity(role);
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<RoleDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(RoleDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public RoleDto activate(Long id) {
        Role entity = find(id);
        entity.setIsActive(true);
        return RoleDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public RoleDto deactivate(Long id) {
        Role entity = find(id);
        entity.setIsActive(false);
        return RoleDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<RoleDto> createBulk(java.util.List<RoleDto> requests) {
        java.util.List<RoleDto> results = new java.util.ArrayList<>();
        for (RoleDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<RoleDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(RoleDto::fromEntity);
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

}
