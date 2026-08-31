package com.domainverse.entity.proptech;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "proptech_tenants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tenant extends BaseEntity {

    @Column(name = "tenant_code", length = 50)
    private String tenantCode;

    @Column(name = "first_name", length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "property_id")
    private Long propertyId;

    @Column(name = "lease_start")
    private LocalDate leaseStart;

    @Column(name = "lease_end")
    private LocalDate leaseEnd;

    @Column(name = "rent_amount", precision = 19, scale = 4)
    private BigDecimal rentAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private TenantStatus status;

    public enum TenantStatus {
        ACTIVE, MOVED_OUT, EVICTED
    }

}