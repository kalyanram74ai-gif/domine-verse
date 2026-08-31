package com.domainverse.dto;

import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BulkOperationResult {

    private int totalRequested;
    private int successCount;
    private int failureCount;
    @Builder.Default
    private List<Long> successIds = new ArrayList<>();
    @Builder.Default
    private List<String> errors = new ArrayList<>();

    public static BulkOperationResult empty() {
        return BulkOperationResult.builder()
                .totalRequested(0).successCount(0).failureCount(0).build();
    }

    public void addSuccess(Long id) {
        successCount++;
        successIds.add(id);
    }

    public void addError(String message) {
        failureCount++;
        errors.add(message);
    }

    public boolean isPartialSuccess() {
        return successCount > 0 && failureCount > 0;
    }

    public boolean isFullSuccess() {
        return failureCount == 0 && successCount > 0;
    }
}
