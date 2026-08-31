package com.domainverse.util;

import com.domainverse.exception.BadRequestException;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.regex.Pattern;

public final class ValidationUtils {
    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern PHONE = Pattern.compile("^[+]?[0-9]{7,15}$");

    private ValidationUtils() {}

    public static void requireNonNull(Object value, String field) {
        if (value == null) throw new BadRequestException(field + " is required");
    }

    public static void requireNonBlank(String value, String field) {
        if (value == null || value.isBlank()) throw new BadRequestException(field + " is required");
    }

    public static void requirePositive(BigDecimal value, String field) {
        if (value == null || value.compareTo(BigDecimal.ZERO) <= 0)
            throw new BadRequestException(field + " must be positive");
    }

    public static void requireNonNegative(BigDecimal value, String field) {
        if (value == null || value.compareTo(BigDecimal.ZERO) < 0)
            throw new BadRequestException(field + " cannot be negative");
    }

    public static void requireValidEmail(String email) {
        if (email == null || !EMAIL.matcher(email).matches())
            throw new BadRequestException("Invalid email format");
    }

    public static void requireValidPhone(String phone) {
        if (phone != null && !phone.isBlank() && !PHONE.matcher(phone.replaceAll("[\\s-]", "")).matches())
            throw new BadRequestException("Invalid phone number");
    }

    public static void requireInRange(int value, int min, int max, String field) {
        if (value < min || value > max)
            throw new BadRequestException(field + " must be between " + min + " and " + max);
    }

    public static void requireNotEmpty(Collection<?> collection, String field) {
        if (collection == null || collection.isEmpty())
            throw new BadRequestException(field + " cannot be empty");
    }

    public static String sanitize(String input) {
        if (input == null) return null;
        return input.trim().replaceAll("[<>\"']", "");
    }
}
