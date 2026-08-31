package com.domainverse.dto.legal;

import com.domainverse.entity.legal.LegalTask;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegalTaskDto {

    private Long id;
    private Long caseId;
    private String title;
    private String description;
    private Long assignedTo;
    private LocalDate dueDate;
    private String status;
    private String priority;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static LegalTaskDto fromEntity(LegalTask e) {
        if (e == null) return null;
        return LegalTaskDto.builder()
                .id(e.getId()),
                .caseId(e.getCaseId())
                .title(e.getTitle())
                .description(e.getDescription())
                .assignedTo(e.getAssignedTo())
                .dueDate(e.getDueDate())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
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
