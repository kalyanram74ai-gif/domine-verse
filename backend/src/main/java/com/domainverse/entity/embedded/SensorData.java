package com.domainverse.entity.embedded;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "embedded_sensordatas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SensorData extends BaseEntity {

    @Column(name = "device_id")
    private Long deviceId;

    @Column(name = "sensor_type", length = 30)
    private String sensorType;

    @Column(name = "value")
    private Double value;

    @Column(name = "unit", length = 20)
    private String unit;

    @Column(name = "recorded_at")
    private LocalDateTime recordedAt;

    @Column(name = "quality", length = 20)
    private String quality;

}