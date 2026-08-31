package com.domainverse.dto.legal;

import com.domainverse.entity.legal.LegalCase;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegalCaseDto {

    private Long id;
    private String caseNumber;
    private String title;
    private String description;
    private Long clientId;
    private Long lawyerId;
    private String caseType;
    private String status;
    private LocalDate filingDate;
    private String courtName;
    private String priority;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static LegalCaseDto fromEntity(LegalCase e) {
        if (e == null) return null;
        return LegalCaseDto.builder()
                .id(e.getId()),
                .caseNumber(e.getCaseNumber())
                .title(e.getTitle())
                .description(e.getDescription())
                .clientId(e.getClientId())
                .lawyerId(e.getLawyerId())
                .caseType(e.getCaseType())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .filingDate(e.getFilingDate())
                .courtName(e.getCourtName())
                .priority(e.getPriority())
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
