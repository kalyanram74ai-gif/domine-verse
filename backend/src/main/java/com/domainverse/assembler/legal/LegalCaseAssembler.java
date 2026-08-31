package com.domainverse.assembler.legal;

import com.domainverse.dto.legal.LegalCaseDto;
import com.domainverse.entity.legal.LegalCase;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class LegalCaseAssembler {

    public LegalCaseDto toModel(LegalCase entity) {
        return LegalCaseDto.fromEntity(entity);
    }

    public List<LegalCaseDto> toModelList(List<LegalCase> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<LegalCaseDto> toModelList(Page<LegalCase> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public LegalCaseDto toModelSafe(LegalCase entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<LegalCase> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
