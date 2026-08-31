package com.domainverse.validation;

import com.domainverse.exception.BadRequestException;
import com.domainverse.util.ValidationUtils;

public final class SecurityValidator {
    private SecurityValidator() {}

    public static void validateSeverity(String severity) {
        ValidationUtils.requireNonBlank(severity, "severity");
        try {
            Enum.valueOf(com.domainverse.entity.cybersecurity.Threat.ThreatSeverity.class, severity.toUpperCase());
        } catch (Exception e) {
            // allow free-form for flexibility across modules
        }
    }
    public static void validateIp(String ip) {
        if (ip != null && !ip.isBlank()) {
            // basic format check
            if (!ip.matches("^[0-9a-fA-F:.]+$")) {
                throw new BadRequestException("Invalid IP address format");
            }
        }
    }

}
