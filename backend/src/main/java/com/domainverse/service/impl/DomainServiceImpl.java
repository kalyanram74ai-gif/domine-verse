package com.domainverse.service.impl;

import com.domainverse.dto.DomainDto;
import com.domainverse.entity.Domain;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.DomainRepository;
import com.domainverse.service.DomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DomainServiceImpl implements DomainService {

    private final DomainRepository domainRepository;

    public DomainServiceImpl(DomainRepository domainRepository) {
        this.domainRepository = domainRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DomainDto> getAllDomains() {
        return domainRepository.findAll().stream()
                .map(DomainDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DomainDto> getActiveDomains() {
        return domainRepository.findByIsActiveTrueOrderByDisplayOrderAsc().stream()
                .map(DomainDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public DomainDto getDomainById(Long id) {
        Domain domain = domainRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Domain", "id", id));
        return DomainDto.fromEntity(domain);
    }

    @Override
    @Transactional(readOnly = true)
    public DomainDto getDomainByCode(String code) {
        Domain domain = domainRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Domain", "code", code));
        return DomainDto.fromEntity(domain);
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<DomainDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(DomainDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public DomainDto activate(Long id) {
        Domain entity = find(id);
        entity.setIsActive(true);
        return DomainDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public DomainDto deactivate(Long id) {
        Domain entity = find(id);
        entity.setIsActive(false);
        return DomainDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<DomainDto> createBulk(java.util.List<DomainDto> requests) {
        java.util.List<DomainDto> results = new java.util.ArrayList<>();
        for (DomainDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<DomainDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(DomainDto::fromEntity);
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
