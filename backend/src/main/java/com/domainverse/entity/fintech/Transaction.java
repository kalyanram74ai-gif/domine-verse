package com.domainverse.entity.fintech;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fintech_transactions", indexes = {
        @Index(name = "idx_txn_ref", columnList = "reference_number", unique = true),
        @Index(name = "idx_txn_user", columnList = "user_id"),
        @Index(name = "idx_txn_account", columnList = "account_id"),
        @Index(name = "idx_txn_status", columnList = "status"),
        @Index(name = "idx_txn_type", columnList = "transaction_type"),
        @Index(name = "idx_txn_created", columnList = "created_at")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction extends BaseEntity {

    @Column(name = "reference_number", nullable = false, unique = true, length = 50)
    private String referenceNumber;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "account_id")
    private Long accountId;

    @Column(name = "wallet_id")
    private Long walletId;

    @Column(name = "counterparty_account_id")
    private Long counterpartyAccountId;

    @Column(name = "counterparty_name", length = 150)
    private String counterpartyName;

    @Column(name = "counterparty_account_number", length = 50)
    private String counterpartyAccountNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", nullable = false, length = 30)
    private TransactionType transactionType;

    @Enumerated(EnumType.STRING)
    @Column(name = "direction", nullable = false, length = 10)
    private Direction direction;

    @Column(name = "amount", precision = 19, scale = 4, nullable = false)
    private BigDecimal amount;

    @Column(name = "fee", precision = 19, scale = 4)
    private BigDecimal fee = BigDecimal.ZERO;

    @Column(name = "net_amount", precision = 19, scale = 4)
    private BigDecimal netAmount;

    @Column(name = "currency", nullable = false, length = 3)
    private String currency = "USD";

    @Column(name = "exchange_rate", precision = 18, scale = 8)
    private BigDecimal exchangeRate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private TransactionStatus status = TransactionStatus.PENDING;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "category", length = 50)
    private String category;

    @Column(name = "merchant_name", length = 150)
    private String merchantName;

    @Column(name = "merchant_category_code", length = 10)
    private String merchantCategoryCode;

    @Column(name = "channel", length = 30)
    private String channel;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "device_info", length = 255)
    private String deviceInfo;

    @Column(name = "processed_at")
    private LocalDateTime processedAt;

    @Column(name = "failed_reason", length = 500)
    private String failedReason;

    @Column(name = "is_flagged")
    private Boolean isFlagged = false;

    @Column(name = "risk_score")
    private Integer riskScore;

    @Column(name = "external_reference", length = 100)
    private String externalReference;

    public enum TransactionType {
        TRANSFER, PAYMENT, DEPOSIT, WITHDRAWAL, REFUND, FEE, INTEREST,
        CARD_PURCHASE, CARD_REFUND, WALLET_TOPUP, WALLET_WITHDRAWAL,
        BILL_PAYMENT, SALARY, INVESTMENT, LOAN_DISBURSEMENT, LOAN_REPAYMENT
    }

    public enum Direction {
        CREDIT, DEBIT
    }

    public enum TransactionStatus {
        PENDING, PROCESSING, COMPLETED, FAILED, CANCELLED, REVERSED, ON_HOLD
    }
}
