package com.domainverse.entity.networking;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "networking_networkperformances", indexes = {
        @Index(name = "idx_networking_networkperformance_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NetworkPerformance extends BaseEntity {

    @Column(name = "device_id")
    private Long deviceId;

    @Column(name = "metric_type", length = 50)
    private String metricType;

    @Column(name = "value")
    private Double value;

    @Column(name = "unit", length = 20)
    private String unit;

    @Column(name = "recorded_at")
    private LocalDateTime recordedAt;

    @Column(name = "min_value")
    private Double minValue;

    @Column(name = "max_value")
    private Double maxValue;

    @Column(name = "avg_value")
    private Double avgValue;

}