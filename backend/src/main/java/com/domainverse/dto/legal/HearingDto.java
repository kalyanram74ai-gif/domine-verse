package com.domainverse.dto.legal;

import com.domainverse.entity.legal.Hearing;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HearingDto {

    private Long id;
    private Long caseId;
    private LocalDateTime hearingDate;
    private String courtRoom;
    private String judgeName;
    private String status;
    private String notes;
    private String outcome;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static HearingDto fromEntity(Hearing e) {
        if (e == null) return null;
        return HearingDto.builder()
                .id(e.getId()),
                .caseId(e.getCaseId())
                .hearingDate(e.getHearingDate())
                .courtRoom(e.getCourtRoom())
                .judgeName(e.getJudgeName())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .notes(e.getNotes())
                .outcome(e.getOutcome())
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
