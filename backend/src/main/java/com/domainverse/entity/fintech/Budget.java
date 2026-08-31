package com.domainverse.entity.fintech;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "fintech_budgets", indexes = {
        @Index(name = "idx_budget_user", columnList = "user_id"),
        @Index(name = "idx_budget_period", columnList = "period_start, period_end")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Budget extends BaseEntity {

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "category", length = 50)
    private String category;

    @Column(name = "amount_limit", precision = 19, scale = 4, nullable = false)
    private BigDecimal amountLimit;

    @Column(name = "amount_spent", precision = 19, scale = 4)
    private BigDecimal amountSpent = BigDecimal.ZERO;

    @Column(name = "currency", length = 3)
    private String currency = "USD";

    @Column(name = "period_start", nullable = false)
    private LocalDate periodStart;

    @Column(name = "period_end", nullable = false)
    private LocalDate periodEnd;

    @Enumerated(EnumType.STRING)
    @Column(name = "period_type", length = 20)
    private PeriodType periodType = PeriodType.MONTHLY;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    private BudgetStatus status = BudgetStatus.ACTIVE;

    @Column(name = "alert_threshold_percent")
    private Integer alertThresholdPercent = 80;

    @Column(name = "notes", length = 500)
    private String notes;

    public enum PeriodType {
        WEEKLY, MONTHLY, QUARTERLY, YEARLY, CUSTOM
    }

    public enum BudgetStatus {
        ACTIVE, EXCEEDED, COMPLETED, CANCELLED
    }
}
