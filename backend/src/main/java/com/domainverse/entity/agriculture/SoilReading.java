package com.domainverse.entity.agriculture;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "agriculture_soilreadings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SoilReading extends BaseEntity {

    @Column(name = "farm_id")
    private Long farmId;

    @Column(name = "reading_date")
    private LocalDateTime readingDate;

    @Column(name = "ph_level")
    private Double phLevel;

    @Column(name = "nitrogen")
    private Double nitrogen;

    @Column(name = "phosphorus")
    private Double phosphorus;

    @Column(name = "potassium")
    private Double potassium;

    @Column(name = "moisture")
    private Double moisture;

    @Column(name = "temperature")
    private Double temperature;

    @Column(name = "notes", length = 500)
    private String notes;

}