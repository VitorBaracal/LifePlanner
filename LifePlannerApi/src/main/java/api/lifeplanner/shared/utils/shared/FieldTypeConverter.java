package api.lifeplanner.shared.utils.shared;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.shared.exceptions.types.FailureException;
import api.lifeplanner.shared.structures.filters.MultiValue;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Created at: 02/08/2026
 * Author: Vitor Guimarães TI
 * Description: Converts raw string values into typed field values based on {@link EnumTypeData}.
 */

public final class FieldTypeConverter {

    private FieldTypeConverter() { }

    public static Object fromString(BaseFieldAnnotation annotation, String rawValue) {
        return fromString(annotation.type(), annotation.fieldName().name(), rawValue);
    }

    public static Object fromString(EnumTypeData type, String fieldName, String rawValue) {
        switch (type) {
            case STRING:
            case ENUM:
            case TIMESTAMP:
            case DATE:
                return rawValue;
            case LONG:
                return parseLong(fieldName, rawValue);
            case INTEGER:
                return parseInteger(fieldName, rawValue);
            case BOOLEAN:
                return Boolean.valueOf(rawValue);
            case DECIMAL:
                return parseDecimal(fieldName, rawValue);
            case ARRAY:
            default:
                throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
        }
    }

    /**
     * Binds repeated and/or comma-separated query values into a typed {@link MultiValue} for multi-value filters.
     * Accepts {@code status=A,B} and {@code status=A&status=B} (including mixed forms).
     */
    public static MultiValue<Object> fromQueryValues(BaseFieldAnnotation annotation, String[] rawValues) {
        if (rawValues == null || rawValues.length == 0) {
            throw new FailureException(EnumMessageFailure.FEX00026, annotation.fieldName().name());
        }

        List<Object> values = new ArrayList<>();

        for (String rawValue : rawValues) {
            if (rawValue == null || rawValue.isBlank()) {
                continue;
            }
            addCommaSeparatedParts(annotation, rawValue.trim(), values);
        }

        if (values.isEmpty()) {
            throw new FailureException(EnumMessageFailure.FEX00026, annotation.fieldName().name());
        }

        return MultiValue.of(values);
    }

    /**
     * Splits a comma-separated query value into a typed {@link MultiValue} for multi-value filters.
     */
    public static MultiValue<Object> fromCommaSeparated(BaseFieldAnnotation annotation, String rawValue) {
        return fromQueryValues(annotation, new String[] { rawValue });
    }

    private static void addCommaSeparatedParts(BaseFieldAnnotation annotation, String rawValue, List<Object> values) {
        for (String part : rawValue.split(",")) {
            String trimmed = part.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            values.add(fromString(annotation, trimmed));
        }
    }

    public static Long parseLong(String fieldName, String rawValue) {
        try {
            return Long.valueOf(rawValue);
        } catch (NumberFormatException e) {
            throw new FailureException(EnumMessageFailure.FEX00022, fieldName, EnumTypeData.LONG.name());
        }
    }

    public static Integer parseInteger(String fieldName, String rawValue) {
        try {
            return Integer.valueOf(rawValue);
        } catch (NumberFormatException e) {
            throw new FailureException(EnumMessageFailure.FEX00022, fieldName, EnumTypeData.INTEGER.name());
        }
    }

    public static BigDecimal parseDecimal(String fieldName, String rawValue) {
        try {
            return new BigDecimal(rawValue);
        } catch (NumberFormatException e) {
            throw new FailureException(EnumMessageFailure.FEX00022, fieldName, EnumTypeData.DECIMAL.name());
        }
    }
}
