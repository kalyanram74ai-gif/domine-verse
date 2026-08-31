package com.domainverse.mapper.fintech;

import com.domainverse.dto.fintech.AccountDto;
import com.domainverse.dto.fintech.AccountCreateRequest;
import com.domainverse.dto.fintech.AccountUpdateRequest;
import com.domainverse.entity.fintech.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public AccountDto toDto(Account entity) {
        return AccountDto.fromEntity(entity);
    }

    public Account toEntity(AccountCreateRequest request) {
        if (request == null) return null;
        Account entity = Account.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(AccountCreateRequest request, Account entity) {
        if (request == null || entity == null) return;
        // Field mapping applied in service layer via DTO conversion
        // Extended mapping hooks for domain-specific create logic
        if (request.getNotes() != null) {
            // notes handled per entity shape
        }
        if (request.getStatus() != null) {
            // status enum conversion in service
        }
    }

    public void applyUpdate(AccountUpdateRequest request, Account entity) {
        if (request == null || entity == null) return;
        if (request.getIsActive() != null) {
            entity.setIsActive(request.getIsActive());
        }
        if (request.getNotes() != null) {
            // notes
        }
        if (request.getStatus() != null) {
            // status
        }
    }

    public AccountDto toDtoSafe(Account entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
