package com.domainverse.assembler.fintech;

import com.domainverse.dto.fintech.AccountDto;
import com.domainverse.entity.fintech.Account;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class AccountAssembler {

    public AccountDto toModel(Account entity) {
        return AccountDto.fromEntity(entity);
    }

    public List<AccountDto> toModelList(List<Account> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<AccountDto> toModelList(Page<Account> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public AccountDto toModelSafe(Account entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Account> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
