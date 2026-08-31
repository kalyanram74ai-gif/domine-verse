package com.domainverse.dto.healthcare;

import com.domainverse.entity.healthcare.HospitalBilling;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalBillingDto {

    private Long id;
    private Long patientId;
    private String billNumber;
    private Long appointmentId;
    private BigDecimal totalAmount;
    private BigDecimal paidAmount;
    private BigDecimal discount;
    private BigDecimal tax;
    private String status;
    private LocalDate billDate;
    private LocalDate dueDate;
    private String paymentMethod;
    private String items;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static HospitalBillingDto fromEntity(HospitalBilling e) {
        if (e == null) return null;
        return HospitalBillingDto.builder()
                .id(e.getId())
                .patientId(e.getPatientId())
                .billNumber(e.getBillNumber())
                .appointmentId(e.getAppointmentId())
                .totalAmount(e.getTotalAmount())
                .paidAmount(e.getPaidAmount())
                .discount(e.getDiscount())
                .tax(e.getTax())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .billDate(e.getBillDate())
                .dueDate(e.getDueDate())
                .paymentMethod(e.getPaymentMethod())
                .items(e.getItems())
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
