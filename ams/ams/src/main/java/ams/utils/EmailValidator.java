package ams.utils;

import java.util.regex.Pattern;

public class EmailValidator {

    // student: name.123456.dept@mhssce.ac.in
    private static final Pattern STUDENT_PATTERN =
            Pattern.compile("^[A-Za-z]+(?:[.\\-][A-Za-z]+)*\\.[0-9]{6}\\.[A-Za-z]+@mhssce\\.ac\\.in$");

    // staff (teacher/mentor): name.dept@mhssce.ac.in
    private static final Pattern STAFF_PATTERN =
            Pattern.compile("^[A-Za-z]+(?:[.\\-][A-Za-z]+)*\\.[A-Za-z]+@mhssce\\.ac\\.in$");

    public static boolean isValidStudentEmail(String email) {
        if (email == null) return false;
        return STUDENT_PATTERN.matcher(email.trim()).matches();
    }

    public static boolean isValidStaffEmail(String email) {
        if (email == null) return false;
        return STAFF_PATTERN.matcher(email.trim()).matches();
    }

    // extract 6-digit roll from student email, or null
    public static String extractRoll(String email) {
        if (!isValidStudentEmail(email)) return null;
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("\\.(\\d{6})\\.").matcher(email);
        if (m.find()) return m.group(1);
        return null;
    }
}
