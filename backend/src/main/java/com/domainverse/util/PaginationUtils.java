package com.domainverse.util;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public final class PaginationUtils {
    private PaginationUtils() {}

    public static Pageable of(int page, int size) {
        return of(page, size, "id", "desc");
    }

    public static Pageable of(int page, int size, String sortBy, String sortDir) {
        int safePage = Math.max(0, page);
        int safeSize = size <= 0 ? AppConstants.DEFAULT_PAGE_SIZE : Math.min(size, AppConstants.MAX_PAGE_SIZE);
        String safeSort = (sortBy == null || sortBy.isBlank()) ? "id" : sortBy;
        Sort sort = "asc".equalsIgnoreCase(sortDir)
                ? Sort.by(safeSort).ascending()
                : Sort.by(safeSort).descending();
        return PageRequest.of(safePage, safeSize, sort);
    }

    public static Pageable unsorted(int page, int size) {
        int safePage = Math.max(0, page);
        int safeSize = size <= 0 ? AppConstants.DEFAULT_PAGE_SIZE : Math.min(size, AppConstants.MAX_PAGE_SIZE);
        return PageRequest.of(safePage, safeSize);
    }
}
