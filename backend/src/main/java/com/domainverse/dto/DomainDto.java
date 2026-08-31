package com.domainverse.dto;

import com.domainverse.entity.Domain;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DomainDto {

    private Long id;
    private String name;
    private String code;
    private String description;
    private String icon;
    private String color;
    private Integer displayOrder;
    private String status;
    private Boolean isActive;

    public static DomainDto fromEntity(Domain domain) {
        if (domain == null) return null;
        return DomainDto.builder()
                .id(domain.getId())
                .name(domain.getName())
                .code(domain.getCode())
                .description(domain.getDescription())
                .icon(domain.getIcon())
                .color(domain.getColor())
                .displayOrder(domain.getDisplayOrder())
                .status(domain.getStatus() != null ? domain.getStatus().name() : null)
                .isActive(domain.getIsActive())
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
