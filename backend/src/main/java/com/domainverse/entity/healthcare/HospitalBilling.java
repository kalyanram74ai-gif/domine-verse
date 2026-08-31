package com.domainverse.entity.healthcare;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "healthcare_hospitalbillings", indexes = {
        @Index(name = "idx_healthcare_hospitalbilling_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalBilling extends BaseEntity {

    @Column(name = "patient_id")
    private Long patientId;

    @Column(name = "bill_number", length = 50)
    private String billNumber;

    @Column(name = "appointment_id")
    private Long appointmentId;

    @Column(name = "total_amount", precision = 19, scale = 4)
    private BigDecimal totalAmount;

    @Column(name = "paid_amount", precision = 19, scale = 4)
    private BigDecimal paidAmount;

    @Column(name = "discount", precision = 19, scale = 4)
    private BigDecimal discount;

    @Column(name = "tax", precision = 19, scale = 4)
    private BigDecimal tax;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private BillingStatus status;

    @Column(name = "bill_date")
    private LocalDate billDate;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(name = "payment_method", length = 30)
    private String paymentMethod;

    @Column(name = "items", columnDefinition = "TEXT")
    private String items;

    public enum BillingStatus {
        PENDING, PARTIAL, PAID, OVERDUE, CANCELLED, REFUNDED
    }

}