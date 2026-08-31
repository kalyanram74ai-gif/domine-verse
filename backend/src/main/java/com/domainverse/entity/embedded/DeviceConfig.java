package com.domainverse.entity.embedded;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "embedded_deviceconfigs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceConfig extends BaseEntity {

    @Column(name = "device_id")
    private Long deviceId;

    @Column(name = "config_key", length = 100)
    private String configKey;

    @Column(name = "config_value", length = 500)
    private String configValue;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}