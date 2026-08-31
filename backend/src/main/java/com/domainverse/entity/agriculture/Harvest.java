package com.domainverse.entity.agriculture;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "agriculture_harvests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Harvest extends BaseEntity {

    @Column(name = "crop_id")
    private Long cropId;

    @Column(name = "farm_id")
    private Long farmId;

    @Column(name = "harvest_date")
    private LocalDate harvestDate;

    @Column(name = "quantity", precision = 19, scale = 4)
    private BigDecimal quantity;

    @Column(name = "unit", length = 20)
    private String unit;

    @Column(name = "quality", length = 30)
    private String quality;

    @Column(name = "storage_location", length = 100)
    private String storageLocation;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private HarvestStatus status;

    public enum HarvestStatus {
        PENDING, STORED, SOLD, DAMAGED
    }

}