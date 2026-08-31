package com.domainverse.validation;

import com.domainverse.exception.BadRequestException;
import com.domainverse.util.ValidationUtils;

public final class FinTechValidator {
    private FinTechValidator() {}

    public static void validateTransfer(java.math.BigDecimal amount, java.math.BigDecimal balance) {
        ValidationUtils.requirePositive(amount, "amount");
        if (balance != null && amount.compareTo(balance) > 0) {
            throw new BadRequestException("Insufficient funds");
        }
    }
    public static void validateAccountNumber(String accountNumber) {
        ValidationUtils.requireNonBlank(accountNumber, "accountNumber");
        if (accountNumber.length() < 5) throw new BadRequestException("Invalid account number");
    }
    public static void validateCurrency(String currency) {
        if (currency == null || currency.length() != 3) {
            throw new BadRequestException("Currency must be a 3-letter ISO code");
        }
    }

}
