package com.domainverse.entity.embedded;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "embedded_firmwares")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Firmware extends BaseEntity {

    @Column(name = "device_type", length = 50)
    private String deviceType;

    @Column(name = "version", length = 30)
    private String version;

    @Column(name = "release_notes", columnDefinition = "TEXT")
    private String releaseNotes;

    @Column(name = "file_url", length = 500)
    private String fileUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private FirmwareStatus status;

    @Column(name = "released_at")
    private LocalDateTime releasedAt;

    public enum FirmwareStatus {
        DRAFT, RELEASED, DEPRECATED
    }

}