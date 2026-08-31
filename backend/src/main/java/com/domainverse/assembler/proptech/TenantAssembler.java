package com.domainverse.assembler.proptech;

import com.domainverse.dto.proptech.TenantDto;
import com.domainverse.entity.proptech.Tenant;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class TenantAssembler {

    public TenantDto toModel(Tenant entity) {
        return TenantDto.fromEntity(entity);
    }

    public List<TenantDto> toModelList(List<Tenant> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<TenantDto> toModelList(Page<Tenant> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public TenantDto toModelSafe(Tenant entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Tenant> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
