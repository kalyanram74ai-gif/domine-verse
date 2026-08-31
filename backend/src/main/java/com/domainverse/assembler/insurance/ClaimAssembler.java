package com.domainverse.assembler.insurance;

import com.domainverse.dto.insurance.ClaimDto;
import com.domainverse.entity.insurance.Claim;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ClaimAssembler {

    public ClaimDto toModel(Claim entity) {
        return ClaimDto.fromEntity(entity);
    }

    public List<ClaimDto> toModelList(List<Claim> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<ClaimDto> toModelList(Page<Claim> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public ClaimDto toModelSafe(Claim entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Claim> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
