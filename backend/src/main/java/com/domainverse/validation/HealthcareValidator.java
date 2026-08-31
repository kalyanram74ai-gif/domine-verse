package com.domainverse.validation;

import com.domainverse.exception.BadRequestException;
import com.domainverse.util.ValidationUtils;

public final class HealthcareValidator {
    private HealthcareValidator() {}

    public static void validateAppointmentSlot(java.time.LocalDate date, java.time.LocalTime time) {
        if (date == null) throw new BadRequestException("Appointment date is required");
        if (date.isBefore(java.time.LocalDate.now())) {
            throw new BadRequestException("Cannot book appointment in the past");
        }
        if (time == null) throw new BadRequestException("Appointment time is required");
    }
    public static void validatePatientAge(java.time.LocalDate dob) {
        if (dob != null && dob.isAfter(java.time.LocalDate.now())) {
            throw new BadRequestException("Date of birth cannot be in the future");
        }
    }

}
