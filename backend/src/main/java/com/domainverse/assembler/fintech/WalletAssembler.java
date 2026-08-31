package com.domainverse.assembler.fintech;

import com.domainverse.dto.fintech.WalletDto;
import com.domainverse.entity.fintech.Wallet;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class WalletAssembler {

    public WalletDto toModel(Wallet entity) {
        return WalletDto.fromEntity(entity);
    }

    public List<WalletDto> toModelList(List<Wallet> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<WalletDto> toModelList(Page<Wallet> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public WalletDto toModelSafe(Wallet entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Wallet> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
