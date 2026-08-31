package com.domainverse.entity.proptech;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "proptech_rentals")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rental extends BaseEntity {

    @Column(name = "property_id")
    private Long propertyId;

    @Column(name = "tenant_id")
    private Long tenantId;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "monthly_rent", precision = 19, scale = 4)
    private BigDecimal monthlyRent;

    @Column(name = "deposit", precision = 19, scale = 4)
    private BigDecimal deposit;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private RentalStatus status;

    public enum RentalStatus {
        ACTIVE, EXPIRED, TERMINATED
    }

}