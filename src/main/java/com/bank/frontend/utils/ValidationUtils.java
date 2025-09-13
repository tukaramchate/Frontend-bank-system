package com.bank.frontend.utils;

import java.math.BigDecimal;
import java.util.regex.Pattern;

public class ValidationUtils {

    // Email validation pattern
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    // Phone number validation pattern (Indian format)
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^[6-9]\\d{9}$");

    // Account number pattern (10-12 digits)
    private static final Pattern ACCOUNT_PATTERN =
            Pattern.compile("^\\d{10,12}$");

    // PIN code pattern (6 digits)
    private static final Pattern PIN_PATTERN =
            Pattern.compile("^\\d{6}$");

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }

    public static boolean isValidAccountNumber(String accountNumber) {
        return accountNumber != null && ACCOUNT_PATTERN.matcher(accountNumber).matches();
    }

    public static boolean isValidPinCode(String pinCode) {
        return pinCode != null && PIN_PATTERN.matcher(pinCode).matches();
    }

    public static boolean isNotEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }

    public static boolean isValidAmount(String amountText) {
        if (amountText == null || amountText.trim().isEmpty()) {
            return false;
        }
        try {
            BigDecimal amount = new BigDecimal(amountText);
            return amount.compareTo(BigDecimal.ZERO) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidPassword(String password) {
        if (password == null || password.length() < 6) {
            return false;
        }
        // Password should have at least one letter and one number
        return password.matches(".*[A-Za-z].*") && password.matches(".*\\d.*");
    }

    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        // Name should only contain letters and spaces
        return name.matches("^[A-Za-z\\s]+$");
    }

    public static String sanitizeInput(String input) {
        if (input == null) {
            return "";
        }
        return input.trim().replaceAll("[<>\"'&]", "");
    }

    public static boolean isValidUserId(String userIdText) {
        if (userIdText == null || userIdText.trim().isEmpty()) {
            return false;
        }
        try {
            int userId = Integer.parseInt(userIdText);
            return userId > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}