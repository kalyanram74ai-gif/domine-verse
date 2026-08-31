package com.domainverse.entity.agriculture;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "agriculture_farmers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Farmer extends BaseEntity {

    @Column(name = "farmer_code", length = 50)
    private String farmerCode;

    @Column(name = "first_name", length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "farm_ids", length = 255)
    private String farmIds;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private FarmerStatus status;

    public enum FarmerStatus {
        ACTIVE, INACTIVE
    }

}