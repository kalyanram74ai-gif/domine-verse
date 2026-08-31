package com.domainverse.dto.embedded;

import com.domainverse.entity.embedded.Firmware;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FirmwareDto {

    private Long id;
    private String deviceType;
    private String version;
    private String releaseNotes;
    private String fileUrl;
    private String status;
    private LocalDateTime releasedAt;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static FirmwareDto fromEntity(Firmware e) {
        if (e == null) return null;
        return FirmwareDto.builder()
                .id(e.getId()),
                .deviceType(e.getDeviceType())
                .version(e.getVersion())
                .releaseNotes(e.getReleaseNotes())
                .fileUrl(e.getFileUrl())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .releasedAt(e.getReleasedAt())
                .isActive(e.getIsActive())
                .createdAt(e.getCreatedAt())
                .build();
    }

    public boolean isActiveRecord() {
        return Boolean.TRUE.equals(isActive);
    }

    public String displayLabel() {
        return id != null ? ("#" + id) : "New";
    }

    public boolean hasId() {
        return id != null && id > 0;
    }

}
