package com.domainverse.service;

import com.domainverse.dto.DomainDto;

import java.util.List;

public interface DomainService {

    List<DomainDto> getAllDomains();

    List<DomainDto> getActiveDomains();

    DomainDto getDomainById(Long id);

    DomainDto getDomainByCode(String code);
}
