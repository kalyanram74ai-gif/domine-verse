package com.domainverse.entity.insurance;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "insurance_premiums")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Premium extends BaseEntity {

    @Column(name = "policy_id")
    private Long policyId;

    @Column(name = "amount", precision = 19, scale = 4)
    private BigDecimal amount;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(name = "paid_date")
    private LocalDate paidDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private PremiumStatus status;

    @Column(name = "payment_method", length = 30)
    private String paymentMethod;

    public enum PremiumStatus {
        DUE, PAID, OVERDUE, WAIVED
    }

}