package com.domainverse.dto.legal;

import com.domainverse.entity.legal.CaseDocument;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CaseDocumentDto {

    private Long id;
    private Long caseId;
    private String documentName;
    private String documentType;
    private String fileUrl;
    private Long uploadedBy;
    private LocalDateTime uploadedAt;
    private Integer version;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static CaseDocumentDto fromEntity(CaseDocument e) {
        if (e == null) return null;
        return CaseDocumentDto.builder()
                .id(e.getId()),
                .caseId(e.getCaseId())
                .documentName(e.getDocumentName())
                .documentType(e.getDocumentType())
                .fileUrl(e.getFileUrl())
                .uploadedBy(e.getUploadedBy())
                .uploadedAt(e.getUploadedAt())
                .version(e.getVersion())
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
