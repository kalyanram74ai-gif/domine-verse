package com.domainverse.assembler.insurance;

import com.domainverse.dto.insurance.PolicyDto;
import com.domainverse.entity.insurance.Policy;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class PolicyAssembler {

    public PolicyDto toModel(Policy entity) {
        return PolicyDto.fromEntity(entity);
    }

    public List<PolicyDto> toModelList(List<Policy> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<PolicyDto> toModelList(Page<Policy> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public PolicyDto toModelSafe(Policy entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Policy> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
