package com.domainverse.service.fintech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.fintech.AccountDto;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;

public interface FintechAccountService {
    PageResponse<AccountDto> getAccountsByUser(Long userId, Pageable pageable);
    AccountDto getAccountById(Long id);
    AccountDto getAccountByNumber(String accountNumber);
    AccountDto createAccount(AccountDto request);
    AccountDto updateAccount(Long id, AccountDto request);
    void freezeAccount(Long id);
    void unfreezeAccount(Long id);
    void closeAccount(Long id);
    BigDecimal getTotalBalance(Long userId);

    long countActive();
    java.util.List<FintechAccountDto> listActive();
    FintechAccountDto activate(Long id);
    FintechAccountDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<FintechAccountDto> createBulk(java.util.List<FintechAccountDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
