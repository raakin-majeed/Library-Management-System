package com.library.util;

import java.util.regex.Pattern;

/**
 * InputValidator utility class for validating user inputs
 * Demonstrates: Utility class, Validation logic
 */
public class InputValidator {

    // Email pattern
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    
    // Phone pattern (10 digits)
    private static final Pattern PHONE_PATTERN = 
        Pattern.compile("^[0-9]{10}$");
    
    // ISBN pattern (ISBN-10 or ISBN-13)
    private static final Pattern ISBN_PATTERN = 
        Pattern.compile("^(\\d{10}|\\d{13}|\\d{3}-\\d{1}-\\d{2}-\\d{6}-\\d{1})$");

    /**
     * Validate email address
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Validate phone number
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone.replaceAll("[\\s-]", "")).matches();
    }

    /**
     * Validate ISBN
     */
    public static boolean isValidISBN(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            return false;
        }
        return ISBN_PATTERN.matcher(isbn.replaceAll("-", "")).matches();
    }

    /**
     * Validate if string is not empty
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Validate if integer is positive
     */
    public static boolean isPositiveInteger(int value) {
        return value > 0;
    }

    /**
     * Validate if double is positive
     */
    public static boolean isPositiveDouble(double value) {
        return value > 0.0;
    }

    /**
     * Validate username (alphanumeric and underscore, 3-20 characters)
     */
    public static boolean isValidUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        return username.matches("^[a-zA-Z0-9_]{3,20}$");
    }

    /**
     * Validate password (at least 6 characters)
     */
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }
}
