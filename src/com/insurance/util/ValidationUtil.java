package com.insurance.util;

import java.math.BigDecimal;

import com.insurance.exception.ValidationException;

public final class ValidationUtil {

    private ValidationUtil() {
    }

    // ==========================================
    // VALIDATE REQUIRED TEXT
    // ==========================================

    public static void validateRequired(
            String value, String fieldName) {

        if (value == null || value.isBlank()) {

            throw new ValidationException(
                    fieldName + " is required");
        }
    }

    // ==========================================
    // VALIDATE EMAIL
    // ==========================================

    public static void validateEmail(String email) {

        validateRequired(email, "Email");

        if (!email.trim().matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            throw new ValidationException(
                    "Invalid email address");
        }
    }

    // ==========================================
    // VALIDATE PHONE NUMBER
    // ==========================================

    public static void validatePhone(String phone) {

        validateRequired(phone, "Phone number");

        if (!phone.trim().matches("\\+?[0-9]{10,15}")) {

            throw new ValidationException(
                    "Invalid phone number");
        }
    }

    // ==========================================
    // VALIDATE PASSWORD
    // ==========================================

    public static void validatePassword(String password) {

        validateRequired(password, "Password");

        if (password.length() < 8) {

            throw new ValidationException(
                    "Password must contain at least 8 characters");
        }
    }

    // ==========================================
    // VALIDATE MONETARY AMOUNTS
    // ==========================================

    public static void validatePositiveAmount(
            BigDecimal amount, String fieldName) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new ValidationException(
                    fieldName + " must be greater than zero");
        }
    }

    // ==========================================
    // VALIDATE POSITIVE INTEGERS
    // ==========================================

    public static void validatePositiveNumber(
            int value, String fieldName) {

        if (value <= 0) {

            throw new ValidationException(
                    fieldName + " must be greater than zero");
        }
    }

    // ==========================================
    // VALIDATE REQUIRED OBJECTS
    // ==========================================

    public static void validateNotNull(
            Object value, String fieldName) {

        if (value == null) {

            throw new ValidationException(
                    fieldName + " is required");
        }
    }
}