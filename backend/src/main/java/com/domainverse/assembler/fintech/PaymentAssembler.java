package com.domainverse.assembler.fintech;

import com.domainverse.dto.fintech.PaymentDto;
import com.domainverse.entity.fintech.Payment;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class PaymentAssembler {

    public PaymentDto toModel(Payment entity) {
        return PaymentDto.fromEntity(entity);
    }

    public List<PaymentDto> toModelList(List<Payment> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<PaymentDto> toModelList(Page<Payment> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public PaymentDto toModelSafe(Payment entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Payment> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
