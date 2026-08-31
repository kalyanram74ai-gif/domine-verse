package com.domainverse.entity.networking;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "networking_networklogs", indexes = {
        @Index(name = "idx_networking_networklog_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NetworkLog extends BaseEntity {

    @Column(name = "device_id")
    private Long deviceId;

    @Column(name = "log_level", length = 20)
    private String logLevel;

    @Column(name = "event_type", length = 50)
    private String eventType;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Column(name = "source_ip", length = 45)
    private String sourceIp;

    @Column(name = "destination_ip", length = 45)
    private String destinationIp;

    @Column(name = "protocol", length = 20)
    private String protocol;

    @Column(name = "port")
    private Integer port;

}