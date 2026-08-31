package com.domainverse.mapper.fintech;

import com.domainverse.dto.fintech.PaymentDto;
import com.domainverse.dto.fintech.PaymentCreateRequest;
import com.domainverse.dto.fintech.PaymentUpdateRequest;
import com.domainverse.entity.fintech.Payment;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

    public PaymentDto toDto(Payment entity) {
        return PaymentDto.fromEntity(entity);
    }

    public Payment toEntity(PaymentCreateRequest request) {
        if (request == null) return null;
        Payment entity = Payment.builder().build();
        entity.setIsActive(true);
        applyCreate(request, entity);
        return entity;
    }

    public void applyCreate(PaymentCreateRequest request, Payment entity) {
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

    public void applyUpdate(PaymentUpdateRequest request, Payment entity) {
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

    public PaymentDto toDtoSafe(Payment entity) {
        try {
            return toDto(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
