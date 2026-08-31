package com.domainverse.dto.cybersecurity;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CybersecurityFilterRequest {

    private String keyword;
    private List<String> statuses;
    private List<String> types;
    private List<String> categories;
    private Long userId;
    private Long ownerId;
    private Long relatedId;
    private LocalDate dateFrom;
    private LocalDate dateTo;
    private LocalDateTime createdFrom;
    private LocalDateTime createdTo;
    private BigDecimal amountMin;
    private BigDecimal amountMax;
    private Boolean isActive;
    private Boolean isFlagged;
    private String sortBy;
    private String sortDir;
    private Integer page;
    private Integer size;
    private String exportFormat;
    private List<Long> ids;

    public int safePage() {
        return page == null || page < 0 ? 0 : page;
    }

    public int safeSize() {
        if (size == null || size < 1) return 10;
        return Math.min(size, 100);
    }

    public boolean hasKeyword() {
        return keyword != null && !keyword.isBlank();
    }

    public boolean hasStatuses() {
        return statuses != null && !statuses.isEmpty();
    }

    public boolean hasDateRange() {
        return dateFrom != null || dateTo != null;
    }

    public boolean hasAmountRange() {
        return amountMin != null || amountMax != null;
    }

    public boolean hasIds() {
        return ids != null && !ids.isEmpty();
    }

    public String safeSortBy() {
        return sortBy == null || sortBy.isBlank() ? "id" : sortBy;
    }

    public boolean isAscending() {
        return "asc".equalsIgnoreCase(sortDir);
    }
}
