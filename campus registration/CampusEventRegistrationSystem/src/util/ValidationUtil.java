package util;

import java.time.LocalDate;
import java.util.regex.Pattern;

public final class ValidationUtil {
    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private ValidationUtil() { }
    public static boolean isBlank(String value) { return value == null || value.trim().isEmpty(); }
    public static boolean isEmail(String value) { return value != null && EMAIL.matcher(value.trim()).matches(); }
    public static boolean isPhone(String value) { return value != null && value.matches("[0-9+ -]{7,15}"); }
    public static String passwordError(String password) {
        if (password == null || password.length() < 8) return "Password must have at least 8 characters.";
        if (!password.matches(".*[A-Z].*") || !password.matches(".*[a-z].*") || !password.matches(".*[0-9].*")) return "Password needs upper-case, lower-case, and a number.";
        return null;
    }
    public static boolean isFutureOrToday(LocalDate date) { return date != null && !date.isBefore(LocalDate.now()); }
}
