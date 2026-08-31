package com.domainverse.dto.fintech;

import com.domainverse.entity.fintech.Transaction;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionDto {
    private Long id;
    private String referenceNumber;
    private Long userId;
    private Long accountId;
    private Long walletId;
    private String counterpartyName;
    private String counterpartyAccountNumber;
    private String transactionType;
    private String direction;
    private BigDecimal amount;
    private BigDecimal fee;
    private BigDecimal netAmount;
    private String currency;
    private String status;
    private String description;
    private String category;
    private String merchantName;
    private String channel;
    private LocalDateTime processedAt;
    private Boolean isFlagged;
    private Integer riskScore;
    private LocalDateTime createdAt;

    public static TransactionDto fromEntity(Transaction e) {
        if (e == null) return null;
        return TransactionDto.builder()
                .id(e.getId())
                .referenceNumber(e.getReferenceNumber())
                .userId(e.getUserId())
                .accountId(e.getAccountId())
                .walletId(e.getWalletId())
                .counterpartyName(e.getCounterpartyName())
                .counterpartyAccountNumber(e.getCounterpartyAccountNumber())
                .transactionType(e.getTransactionType() != null ? e.getTransactionType().name() : null)
                .direction(e.getDirection() != null ? e.getDirection().name() : null)
                .amount(e.getAmount())
                .fee(e.getFee())
                .netAmount(e.getNetAmount())
                .currency(e.getCurrency())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .description(e.getDescription())
                .category(e.getCategory())
                .merchantName(e.getMerchantName())
                .channel(e.getChannel())
                .processedAt(e.getProcessedAt())
                .isFlagged(e.getIsFlagged())
                .riskScore(e.getRiskScore())
                .createdAt(e.getCreatedAt())
                .build();
    }
}
