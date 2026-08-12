package api.lifeplanner.shared.utils.shared;

import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.sys.EnumTypeRegex;
import api.lifeplanner.shared.exceptions.types.OperationException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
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
     * Parsed optional {@code startDate} / {@code dueDate} after schedule validation (create or merge-update).
     */
    public record ScheduleDateTimes(LocalDateTime startDate, LocalDateTime dueDate) { }

    /**
     * Create flow: optional ISO {@code startIso} / {@code dueIso} from the request body.
     * Each non-null string must be in the future; when both moments are non-null, {@code start <= due}.
     *
     * @throws OperationException OEX00015 / OEX00014 / OEX00016
     */
    public static ScheduleDateTimes requireValidScheduleForCreate(String startIso, String dueIso) {
        LocalDateTime start = null;
        LocalDateTime due = null;
        if (startIso != null) {
            if (!validateFutureStartDateTime(startIso)) {
                throw new OperationException(EnumMessageOperation.OEX00015);
            }
            start = LocalDateTime.parse(startIso, DateTimeFormatter.ISO_DATE_TIME);
        }
        if (dueIso != null) {
            if (!validateFutureDueDateTime(dueIso)) {
                throw new OperationException(EnumMessageOperation.OEX00014);
            }
            due = LocalDateTime.parse(dueIso, DateTimeFormatter.ISO_DATE_TIME);
        }
        if (!validateStartDateNotAfterDueDate(start, due)) {
            throw new OperationException(EnumMessageOperation.OEX00016);
        }
        return new ScheduleDateTimes(start, due);
    }

    /**
     * Update flow: non-null request strings must be in the future; values are merged with current entity moments,
     * then order is validated on the effective pair ({@code start <= due} when both non-null).
     * Apply {@link ScheduleDateTimes#startDate()} / {@link ScheduleDateTimes#dueDate()} only for fields sent in the request.
     *
     * @throws OperationException OEX00015 / OEX00014 / OEX00016
     */
    public static ScheduleDateTimes requireValidScheduleForUpdate(
        String startIso,
        String dueIso,
        LocalDateTime currentStart,
        LocalDateTime currentDue
    ) {
        LocalDateTime effectiveStart = currentStart;
        LocalDateTime effectiveDue = currentDue;
        if (startIso != null) {
            if (!validateFutureStartDateTime(startIso)) {
                throw new OperationException(EnumMessageOperation.OEX00015);
            }
            effectiveStart = LocalDateTime.parse(startIso, DateTimeFormatter.ISO_DATE_TIME);
        }
        if (dueIso != null) {
            if (!validateFutureDueDateTime(dueIso)) {
                throw new OperationException(EnumMessageOperation.OEX00014);
            }
            effectiveDue = LocalDateTime.parse(dueIso, DateTimeFormatter.ISO_DATE_TIME);
        }
        if (!validateStartDateNotAfterDueDate(effectiveStart, effectiveDue)) {
            throw new OperationException(EnumMessageOperation.OEX00016);
        }
        return new ScheduleDateTimes(effectiveStart, effectiveDue);
    }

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
     * Validates an ISO-8601 datetime string: must match {@link #validateTimeStamp(String)},
     * parse successfully, and represent a moment strictly after {@link LocalDateTime#now()} (not elapsed).
     */
    public static boolean validateFutureIsoDateTime(String timeStamp) {
        if (timeStamp == null || timeStamp.isBlank()) {
            return false;
        }
        if (!validateTimeStamp(timeStamp)) {
            return false;
        }
        try {
            LocalDateTime parsed = LocalDateTime.parse(timeStamp, DateTimeFormatter.ISO_DATE_TIME);
            return parsed.isAfter(LocalDateTime.now());
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Same as {@link #validateFutureIsoDateTime(String)}; kept for call sites that name the field {@code dueDate}.
     */
    public static boolean validateFutureDueDateTime(String timeStamp) {
        return validateFutureIsoDateTime(timeStamp);
    }

    /**
     * Same as {@link #validateFutureIsoDateTime(String)}; use for {@code startDate}.
     */
    public static boolean validateFutureStartDateTime(String timeStamp) {
        return validateFutureIsoDateTime(timeStamp);
    }

    /**
     * When both moments are non-null, start must not be after due ({@code start <= due}).
     */
    public static boolean validateStartDateNotAfterDueDate(LocalDateTime start, LocalDateTime due) {
        if (start == null || due == null) {
            return true;
        }
        return !start.isAfter(due);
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
