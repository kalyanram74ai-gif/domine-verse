package com.domainverse.entity.healthcare;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "healthcare_doctors", indexes = {
        @Index(name = "idx_healthcare_doctor_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor extends BaseEntity {

    @Column(name = "doctor_code", length = 50)
    private String doctorCode;

    @Column(name = "first_name", length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(name = "specialization", length = 100)
    private String specialization;

    @Column(name = "department", length = 100)
    private String department;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "license_number", length = 50)
    private String licenseNumber;

    @Column(name = "years_of_experience")
    private Integer yearsOfExperience;

    @Column(name = "consultation_fee", precision = 19, scale = 4)
    private BigDecimal consultationFee;

    @Enumerated(EnumType.STRING)
    @Column(name = "availability_status", length = 30)
    private AvailabilityStatus availabilityStatus;

    @Column(name = "bio", columnDefinition = "TEXT")
    private String bio;

    public enum AvailabilityStatus {
        AVAILABLE, BUSY, ON_LEAVE, UNAVAILABLE
    }

}