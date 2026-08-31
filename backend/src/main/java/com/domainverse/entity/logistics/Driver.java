package com.domainverse.entity.logistics;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "logistics_drivers", indexes = {
        @Index(name = "idx_logistics_driver_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Driver extends BaseEntity {

    @Column(name = "driver_code", length = 50)
    private String driverCode;

    @Column(name = "first_name", length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(name = "license_number", length = 50)
    private String licenseNumber;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "email", length = 100)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private DriverStatus status;

    @Column(name = "vehicle_id")
    private Long vehicleId;

    @Column(name = "rating")
    private Double rating;

    @Column(name = "total_deliveries")
    private Integer totalDeliveries;

    public enum DriverStatus {
        AVAILABLE, ON_DUTY, OFF_DUTY, ON_LEAVE, SUSPENDED
    }

}