package com.domainverse.dto.fintech;

import com.domainverse.entity.fintech.Account;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountDto {
    private Long id;
    private String accountNumber;
    private Long userId;
    private String accountName;
    private String accountType;
    private String currency;
    private BigDecimal balance;
    private BigDecimal availableBalance;
    private BigDecimal holdBalance;
    private String status;
    private String iban;
    private String swiftCode;
    private String bankName;
    private String branchCode;
    private LocalDateTime openedAt;
    private BigDecimal dailyLimit;
    private BigDecimal monthlyLimit;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static AccountDto fromEntity(Account e) {
        if (e == null) return null;
        return AccountDto.builder()
                .id(e.getId())
                .accountNumber(e.getAccountNumber())
                .userId(e.getUserId())
                .accountName(e.getAccountName())
                .accountType(e.getAccountType() != null ? e.getAccountType().name() : null)
                .currency(e.getCurrency())
                .balance(e.getBalance())
                .availableBalance(e.getAvailableBalance())
                .holdBalance(e.getHoldBalance())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .iban(e.getIban())
                .swiftCode(e.getSwiftCode())
                .bankName(e.getBankName())
                .branchCode(e.getBranchCode())
                .openedAt(e.getOpenedAt())
                .dailyLimit(e.getDailyLimit())
                .monthlyLimit(e.getMonthlyLimit())
                .isActive(e.getIsActive())
                .createdAt(e.getCreatedAt())
                .build();
    }

    public boolean isActiveRecord() {
        return Boolean.TRUE.equals(isActive);
    }

    public String displayLabel() {
        return id != null ? ("#" + id) : "New";
    }

    public boolean hasId() {
        return id != null && id > 0;
    }

}
