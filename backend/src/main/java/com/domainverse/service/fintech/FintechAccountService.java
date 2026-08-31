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
}
