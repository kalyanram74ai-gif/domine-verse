package com.domainverse.service.impl.fintech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.fintech.AccountDto;
import com.domainverse.entity.fintech.Account;
import com.domainverse.exception.BadRequestException;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.fintech.AccountRepository;
import com.domainverse.service.fintech.FintechAccountService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class FintechAccountServiceImpl implements FintechAccountService {

    private final AccountRepository accountRepository;

    public FintechAccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<AccountDto> getAccountsByUser(Long userId, Pageable pageable) {
        Page<Account> page = accountRepository.findByUserId(userId, pageable);
        return PageResponse.from(page.map(AccountDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public AccountDto getAccountById(Long id) {
        return AccountDto.fromEntity(findAccount(id));
    }

    @Override
    @Transactional(readOnly = true)
    public AccountDto getAccountByNumber(String accountNumber) {
        Account account = accountRepository.findAll().stream()
                .filter(a -> accountNumber.equals(a.getAccountNumber()))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Account", "accountNumber", accountNumber));
        return AccountDto.fromEntity(account);
    }

    @Override
    @Transactional
    public AccountDto createAccount(AccountDto request) {
        if (request.getUserId() == null) {
            throw new BadRequestException("User ID is required");
        }
        Account account = Account.builder()
                .accountNumber(generateAccountNumber())
                .userId(request.getUserId())
                .accountName(request.getAccountName() != null ? request.getAccountName() : "Primary Account")
                .accountType(parseAccountType(request.getAccountType()))
                .currency(request.getCurrency() != null ? request.getCurrency() : "USD")
                .balance(BigDecimal.ZERO)
                .availableBalance(BigDecimal.ZERO)
                .holdBalance(BigDecimal.ZERO)
                .status(Account.AccountStatus.ACTIVE)
                .iban(request.getIban())
                .swiftCode(request.getSwiftCode())
                .bankName(request.getBankName())
                .branchCode(request.getBranchCode())
                .openedAt(LocalDateTime.now())
                .dailyLimit(request.getDailyLimit())
                .monthlyLimit(request.getMonthlyLimit())
                .build();
        account.setIsActive(true);
        return AccountDto.fromEntity(accountRepository.save(account));
    }

    @Override
    @Transactional
    public AccountDto updateAccount(Long id, AccountDto request) {
        Account account = findAccount(id);
        if (request.getAccountName() != null) account.setAccountName(request.getAccountName());
        if (request.getDailyLimit() != null) account.setDailyLimit(request.getDailyLimit());
        if (request.getMonthlyLimit() != null) account.setMonthlyLimit(request.getMonthlyLimit());
        if (request.getBankName() != null) account.setBankName(request.getBankName());
        if (request.getNotes() != null) { /* optional notes via reflection skip */ }
        return AccountDto.fromEntity(accountRepository.save(account));
    }

    @Override
    @Transactional
    public void freezeAccount(Long id) {
        Account account = findAccount(id);
        account.setStatus(Account.AccountStatus.FROZEN);
        accountRepository.save(account);
    }

    @Override
    @Transactional
    public void unfreezeAccount(Long id) {
        Account account = findAccount(id);
        if (account.getStatus() != Account.AccountStatus.FROZEN) {
            throw new BadRequestException("Account is not frozen");
        }
        account.setStatus(Account.AccountStatus.ACTIVE);
        accountRepository.save(account);
    }

    @Override
    @Transactional
    public void closeAccount(Long id) {
        Account account = findAccount(id);
        if (account.getBalance() != null && account.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new BadRequestException("Cannot close account with non-zero balance");
        }
        account.setStatus(Account.AccountStatus.CLOSED);
        account.setClosedAt(LocalDateTime.now());
        account.setIsActive(false);
        accountRepository.save(account);
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getTotalBalance(Long userId) {
        return accountRepository.findByUserId(userId).stream()
                .filter(a -> a.getStatus() == Account.AccountStatus.ACTIVE)
                .map(Account::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private Account findAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account", "id", id));
    }

    private String generateAccountNumber() {
        return "DV" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }

    private Account.AccountType parseAccountType(String type) {
        if (type == null || type.isBlank()) return Account.AccountType.CHECKING;
        try {
            return Account.AccountType.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Account.AccountType.CHECKING;
        }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<FintechAccountDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(FintechAccountDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public FintechAccountDto activate(Long id) {
        FintechAccount entity = find(id);
        entity.setIsActive(true);
        return FintechAccountDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public FintechAccountDto deactivate(Long id) {
        FintechAccount entity = find(id);
        entity.setIsActive(false);
        return FintechAccountDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<FintechAccountDto> createBulk(java.util.List<FintechAccountDto> requests) {
        java.util.List<FintechAccountDto> results = new java.util.ArrayList<>();
        for (FintechAccountDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<FintechAccountDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(FintechAccountDto::fromEntity);
    }

    @Transactional
    public void softDeleteAll(java.util.List<Long> ids) {
        for (Long id : ids) {
            repository.findById(id).ifPresent(e -> {
                e.setIsActive(false);
                repository.save(e);
            });
        }
    }

}
