package com.domainverse.entity.agriculture;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "agriculture_crops")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Crop extends BaseEntity {

    @Column(name = "crop_code", length = 50)
    private String cropCode;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "farm_id")
    private Long farmId;

    @Column(name = "variety", length = 100)
    private String variety;

    @Column(name = "plantation_date")
    private LocalDate plantationDate;

    @Column(name = "expected_harvest_date")
    private LocalDate expectedHarvestDate;

    @Column(name = "actual_harvest_date")
    private LocalDate actualHarvestDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private CropStatus status;

    @Column(name = "area_hectares", precision = 19, scale = 4)
    private BigDecimal areaHectares;

    @Column(name = "yield_expected", precision = 19, scale = 4)
    private BigDecimal yieldExpected;

    @Column(name = "yield_actual", precision = 19, scale = 4)
    private BigDecimal yieldActual;

    public enum CropStatus {
        PLANTED, GROWING, READY, HARVESTED, FAILED
    }

}