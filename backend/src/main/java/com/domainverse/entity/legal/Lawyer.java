package com.domainverse.entity.legal;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "legal_lawyers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lawyer extends BaseEntity {

    @Column(name = "lawyer_code", length = 50)
    private String lawyerCode;

    @Column(name = "first_name", length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "specialization", length = 100)
    private String specialization;

    @Column(name = "bar_number", length = 50)
    private String barNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private LawyerStatus status;

    @Column(name = "years_experience")
    private Integer yearsExperience;

    public enum LawyerStatus {
        ACTIVE, ON_LEAVE, RETIRED
    }

}