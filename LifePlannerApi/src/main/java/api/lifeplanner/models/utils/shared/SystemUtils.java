package api.lifeplanner.models.utils.shared;

import api.lifeplanner.models.enums.modules.sys.EnumTypeRegex;

import java.util.regex.Pattern;

/**
 * Created at: 26/01/2026
 * Author: Vitor Guimarães TI
 * Description: Utility methods shared by the API infrastructure.
 */

public final class SystemUtils {

    private static final Pattern TIMESTAMP_PATTERN =
        Pattern.compile(EnumTypeRegex.TIME_STAMP_REGEX.getPattern());

    private static final Pattern PASSWORD_PATTERN =
        Pattern.compile(EnumTypeRegex.PASSWORD_REGEX.getPattern());

    private SystemUtils() { }

    /**
     * Checks whether a timestamp follows the ISO-8601 format accepted by request validation.
     */
    public static boolean validateTimeStamp(String timestamp) {
        return timestamp != null && TIMESTAMP_PATTERN.matcher(timestamp).matches();
    }

    /**
     * Checks whether the password meets the security criteria.
     */
    public static boolean validatePassword(String password) {
        return password != null && PASSWORD_PATTERN.matcher(password).matches();
    }

    /**
     * Returns a string containing only digit characters.
     */
    public static String onlyDigits(String value) {
        if (value == null) {
            return null;
        }
        return value.replaceAll("[^0-9]", "");
    }

    /**
     * Checks if the cpf is valid.
     */
    public static boolean validateCpf(String cpf) {

        if (cpf.chars().distinct().count() == 1) return false;

        int sum = 0;
        for (int i = 0; i < 9; i++) {
            sum += (cpf.charAt(i) - '0') * (10 - i);
        }

        int remainder = sum % 11;
        int firstDigit = (remainder < 2) ? 0 : 11 - remainder;

        sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += (cpf.charAt(i) - '0') * (11 - i);
        }

        remainder = sum % 11;
        int secondDigit = (remainder < 2) ? 0 : 11 - remainder;

        return firstDigit == (cpf.charAt(9) - '0') && secondDigit == (cpf.charAt(10) - '0');
    }

    /**
     * Checks if the cnpj is valid.
     */
    public static boolean validateCnpj(String cnpj) {

        if (cnpj.chars().distinct().count() == 1) return false;

        int[] weights1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        int sum = 0;

        for (int i = 0; i < 12; i++) {
            sum += (cnpj.charAt(i) - '0') * weights1[i];
        }

        int remainder = sum % 11;
        int firstDigit = (remainder < 2) ? 0 : 11 - remainder;
        int[] weights2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        sum = 0;

        for (int i = 0; i < 13; i++) {
            int value = (i < 12) ? (cnpj.charAt(i) - '0') : firstDigit;
            sum += value * weights2[i];
        }

        remainder = sum % 11;
        int secondDigit = (remainder < 2) ? 0 : 11 - remainder;

        return firstDigit == (cnpj.charAt(12) - '0') && secondDigit == (cnpj.charAt(13) - '0');
    }
}
