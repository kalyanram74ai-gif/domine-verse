package com.domainverse.dto.cybersecurity;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecurityIncidentSearchCriteria {

    private String keyword;
    private String status;
    private String type;
    private String category;
    private Long userId;
    private Long relatedId;
    private LocalDate dateFrom;
    private LocalDate dateTo;
    private Boolean isActive;
    private String sortBy;
    private String sortDir;
    private Integer page;
    private Integer size;

    public int getPageOrDefault() {
        return page != null && page >= 0 ? page : 0;
    }

    public int getSizeOrDefault() {
        return size != null && size > 0 && size <= 100 ? size : 10;
    }

    public String getSortByOrDefault() {
        return sortBy != null && !sortBy.isBlank() ? sortBy : "id";
    }

    public boolean isAscending() {
        return "asc".equalsIgnoreCase(sortDir);
    }

    public boolean hasKeyword() {
        return keyword != null && !keyword.isBlank();
    }

    public boolean hasStatus() {
        return status != null && !status.isBlank();
    }

    public boolean hasDateRange() {
        return dateFrom != null || dateTo != null;
    }

    public boolean hasTypes() {
        return type != null && !type.isBlank();
    }

    public boolean hasCategory() {
        return category != null && !category.isBlank();
    }

    public boolean hasUserId() {
        return userId != null;
    }

    public boolean hasRelatedId() {
        return relatedId != null;
    }

    public boolean isActiveOnly() {
        return Boolean.TRUE.equals(isActive);
    }

    public boolean isInactiveOnly() {
        return Boolean.FALSE.equals(isActive);
    }

    public void normalize() {
        if (keyword != null) keyword = keyword.trim();
        if (status != null) status = status.trim().toUpperCase();
        if (type != null) type = type.trim().toUpperCase();
        if (page != null && page < 0) page = 0;
        if (size != null && size > 100) size = 100;
    }
}
