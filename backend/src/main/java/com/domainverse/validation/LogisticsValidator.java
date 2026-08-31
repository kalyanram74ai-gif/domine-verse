package com.domainverse.validation;

import com.domainverse.exception.BadRequestException;
import com.domainverse.util.ValidationUtils;

public final class LogisticsValidator {
    private LogisticsValidator() {}

    public static void validateTrackingNumber(String tracking) {
        ValidationUtils.requireNonBlank(tracking, "trackingNumber");
    }
    public static void validateWeight(java.math.BigDecimal weight) {
        ValidationUtils.requirePositive(weight, "weight");
    }

}
