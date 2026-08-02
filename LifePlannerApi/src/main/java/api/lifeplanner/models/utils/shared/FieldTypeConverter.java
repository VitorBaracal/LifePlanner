package api.lifeplanner.models.utils.shared;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.models.exceptions.types.FailureException;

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
            case ARRAY:
            case DECIMAL:
            default:
                throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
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
}
