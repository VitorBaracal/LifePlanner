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
}
