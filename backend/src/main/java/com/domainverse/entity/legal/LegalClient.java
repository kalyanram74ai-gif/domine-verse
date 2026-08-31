package com.domainverse.entity.legal;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "legal_legalclients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegalClient extends BaseEntity {

    @Column(name = "client_code", length = 50)
    private String clientCode;

    @Column(name = "first_name", length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "client_type", length = 30)
    private String clientType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private ClientStatus status;

    public enum ClientStatus {
        ACTIVE, INACTIVE, PROSPECT
    }

}