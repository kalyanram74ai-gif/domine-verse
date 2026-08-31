package com.domainverse.entity.agriculture;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "agriculture_irrigations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Irrigation extends BaseEntity {

    @Column(name = "farm_id")
    private Long farmId;

    @Column(name = "crop_id")
    private Long cropId;

    @Column(name = "schedule_date")
    private LocalDate scheduleDate;

    @Column(name = "water_amount_liters", precision = 19, scale = 4)
    private BigDecimal waterAmountLiters;

    @Column(name = "method", length = 50)
    private String method;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private IrrigationStatus status;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    public enum IrrigationStatus {
        SCHEDULED, COMPLETED, SKIPPED, FAILED
    }

}