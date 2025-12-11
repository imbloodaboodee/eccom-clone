package com.ecom.common_lib.utils;

import java.util.UUID;
import java.util.regex.Pattern;

public final class ValidationUtils {

    private ValidationUtils() {
    }

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    private static final Pattern NUMBER_PATTERN =
            Pattern.compile("^-?\\d+(\\.\\d+)?$");

    private static final Pattern VIETNAM_PHONE_PATTERN =
            Pattern.compile("^(0|\\+84)([35789])\\d{8}$");


    public static boolean isNullOrEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

    public static boolean hasMinLength(String s, int min) {
        return s != null && s.trim().length() >= min;
    }

    public static boolean hasMaxLength(String s, int max) {
        return s != null && s.trim().length() <= max;
    }

    public static boolean inLengthRange(String s, int min, int max) {
        if (s == null) return false;
        int len = s.trim().length();
        return len >= min && len <= max;
    }

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isNumeric(String value) {
        return value != null && NUMBER_PATTERN.matcher(value).matches();
    }

    public static boolean isValidUUID(String id) {
        if (id == null) return false;
        try {
            UUID.fromString(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isValidVietnamPhone(String phone) {
        return phone != null && VIETNAM_PHONE_PATTERN.matcher(phone).matches();
    }

    public static <E extends Enum<E>> boolean isValidEnum(Class<E> enumClass, String value) {
        if (value == null) return false;

        try {
            Enum.valueOf(enumClass, value.toUpperCase());
            return true;
        } catch (Exception ex) {
            return false;
        }
    }
}
