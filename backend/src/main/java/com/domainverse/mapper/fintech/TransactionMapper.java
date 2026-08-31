package com.domainverse.mapper.fintech;

import com.domainverse.dto.fintech.TransactionDto;
import com.domainverse.dto.fintech.TransactionCreateRequest;
import com.domainverse.dto.fintech.TransactionUpdateRequest;
import com.domainverse.entity.fintech.Transaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public TransactionDto toDto(Transaction entity) {
        return TransactionDto.fromEntity(entity);
    }

    public Transaction toEntity(TransactionCreateRequest request) {
        if (request == null) return null;
        Transaction entity = Transaction.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(TransactionCreateRequest request, Transaction entity) {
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

    public void applyUpdate(TransactionUpdateRequest request, Transaction entity) {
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

    public TransactionDto toDtoSafe(Transaction entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
