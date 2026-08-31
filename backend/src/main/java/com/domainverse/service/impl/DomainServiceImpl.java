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
}
