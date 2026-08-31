package com.domainverse.entity.agriculture;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "agriculture_farms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Farm extends BaseEntity {

    @Column(name = "farm_code", length = 50)
    private String farmCode;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "owner_id")
    private Long ownerId;

    @Column(name = "location", length = 255)
    private String location;

    @Column(name = "size_hectares", precision = 19, scale = 4)
    private BigDecimal sizeHectares;

    @Column(name = "soil_type", length = 50)
    private String soilType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private FarmStatus status;

    public enum FarmStatus {
        ACTIVE, INACTIVE, SEASONAL
    }

}