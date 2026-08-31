package com.domainverse.entity.fintech;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fintech_wallets", indexes = {
        @Index(name = "idx_wallet_user", columnList = "user_id"),
        @Index(name = "idx_wallet_number", columnList = "wallet_number", unique = true)
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Wallet extends BaseEntity {

    @Column(name = "wallet_number", nullable = false, unique = true, length = 30)
    private String walletNumber;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "wallet_name", length = 100)
    private String walletName;

    @Column(name = "currency", nullable = false, length = 3)
    private String currency = "USD";

    @Column(name = "balance", precision = 19, scale = 4, nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;

    @Column(name = "pending_balance", precision = 19, scale = 4)
    private BigDecimal pendingBalance = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private WalletStatus status = WalletStatus.ACTIVE;

    @Column(name = "is_primary")
    private Boolean isPrimary = false;

    @Column(name = "pin_hash", length = 255)
    private String pinHash;

    @Column(name = "daily_spend_limit", precision = 19, scale = 4)
    private BigDecimal dailySpendLimit;

    @Column(name = "linked_account_id")
    private Long linkedAccountId;

    @Column(name = "last_activity_at")
    private LocalDateTime lastActivityAt;

    public enum WalletStatus {
        ACTIVE, INACTIVE, LOCKED, SUSPENDED, CLOSED
    }
}
