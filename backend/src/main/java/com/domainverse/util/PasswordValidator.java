package com.domainverse.util;

import com.domainverse.exception.BadRequestException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class PasswordValidator {
    private static final int MIN_LENGTH = 8;
    private static final Pattern UPPER = Pattern.compile("[A-Z]");
    private static final Pattern LOWER = Pattern.compile("[a-z]");
    private static final Pattern DIGIT = Pattern.compile("[0-9]");
    private static final Pattern SPECIAL = Pattern.compile("[^A-Za-z0-9]");

    private PasswordValidator() {}

    public static void validate(String password) {
        List<String> errors = new ArrayList<>();
        if (password == null || password.length() < MIN_LENGTH) {
            errors.add("Password must be at least " + MIN_LENGTH + " characters");
        }
        if (password != null) {
            if (!UPPER.matcher(password).find()) errors.add("Password must contain an uppercase letter");
            if (!LOWER.matcher(password).find()) errors.add("Password must contain a lowercase letter");
            if (!DIGIT.matcher(password).find()) errors.add("Password must contain a digit");
            if (!SPECIAL.matcher(password).find()) errors.add("Password must contain a special character");
        }
        if (!errors.isEmpty()) {
            throw new BadRequestException(String.join("; ", errors));
        }
    }

    public static int strengthScore(String password) {
        if (password == null) return 0;
        int score = 0;
        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;
        if (UPPER.matcher(password).find()) score++;
        if (LOWER.matcher(password).find()) score++;
        if (DIGIT.matcher(password).find()) score++;
        if (SPECIAL.matcher(password).find()) score++;
        return score;
    }

    public static String strengthLabel(String password) {
        int s = strengthScore(password);
        if (s <= 2) return "WEAK";
        if (s <= 4) return "MEDIUM";
        return "STRONG";
    }
}
