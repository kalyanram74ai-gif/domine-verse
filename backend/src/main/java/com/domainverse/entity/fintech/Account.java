package com.domainverse.entity.fintech;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fintech_accounts", indexes = {
        @Index(name = "idx_fintech_account_number", columnList = "account_number", unique = true),
        @Index(name = "idx_fintech_account_user", columnList = "user_id"),
        @Index(name = "idx_fintech_account_status", columnList = "status")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account extends BaseEntity {

    @Column(name = "account_number", nullable = false, unique = true, length = 30)
    private String accountNumber;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "account_name", nullable = false, length = 100)
    private String accountName;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false, length = 30)
    private AccountType accountType;

    @Column(name = "currency", nullable = false, length = 3)
    private String currency = "USD";

    @Column(name = "balance", precision = 19, scale = 4, nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;

    @Column(name = "available_balance", precision = 19, scale = 4)
    private BigDecimal availableBalance = BigDecimal.ZERO;

    @Column(name = "hold_balance", precision = 19, scale = 4)
    private BigDecimal holdBalance = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private AccountStatus status = AccountStatus.ACTIVE;

    @Column(name = "iban", length = 34)
    private String iban;

    @Column(name = "swift_code", length = 11)
    private String swiftCode;

    @Column(name = "bank_name", length = 100)
    private String bankName;

    @Column(name = "branch_code", length = 20)
    private String branchCode;

    @Column(name = "opened_at")
    private LocalDateTime openedAt;

    @Column(name = "closed_at")
    private LocalDateTime closedAt;

    @Column(name = "daily_limit", precision = 19, scale = 4)
    private BigDecimal dailyLimit;

    @Column(name = "monthly_limit", precision = 19, scale = 4)
    private BigDecimal monthlyLimit;

    @Column(name = "notes", length = 500)
    private String notes;

    public enum AccountType {
        SAVINGS, CHECKING, CURRENT, BUSINESS, INVESTMENT, JOINT, WALLET_LINKED
    }

    public enum AccountStatus {
        ACTIVE, INACTIVE, FROZEN, CLOSED, PENDING_VERIFICATION, SUSPENDED
    }
}
