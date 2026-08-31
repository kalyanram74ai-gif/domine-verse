package com.domainverse.assembler.fintech;

import com.domainverse.dto.fintech.TransactionDto;
import com.domainverse.entity.fintech.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class TransactionAssembler {

    public TransactionDto toModel(Transaction entity) {
        return TransactionDto.fromEntity(entity);
    }

    public List<TransactionDto> toModelList(List<Transaction> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<TransactionDto> toModelList(Page<Transaction> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public TransactionDto toModelSafe(Transaction entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Transaction> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
