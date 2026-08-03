package api.lifeplanner.models.structures.base;

import api.lifeplanner.models.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.models.exceptions.types.FailureException;
import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.structures.filters.MultiValue;
import api.lifeplanner.models.structures.pagination.PaginationRequest;
import api.lifeplanner.models.utils.shared.SystemUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Abstract base class for all API request structures. Provides automatic mapping and validation using reflection and @BaseFieldAnnotation.
 */

public abstract class BaseRequest {

    private PaginationRequest pagination = new PaginationRequest();

    public PaginationRequest getPagination() {
        return pagination;
    }

    public void setPagination(PaginationRequest pagination) {
        this.pagination = pagination != null ? pagination : new PaginationRequest();
    }

    public void validate() {

        for (Field field : collectDeclaredFieldsWithHierarchy()) {

            if (!field.isAnnotationPresent(BaseFieldAnnotation.class)) {
                continue;
            }

            BaseFieldAnnotation annotation = field.getAnnotation(BaseFieldAnnotation.class);
            field.setAccessible(true);

            try {

                Object value = field.get(this);

                if (annotation.required()) {
                    if (isMissingRequiredValue(value)) {
                        throw new FailureException(EnumMessageFailure.FEX00020, annotation.fieldName().name());
                    }
                }

                if (value != null) {

                    validateType(annotation, value);
                    validateLength(annotation, value);
                }

            } catch (IllegalAccessException e) {
                throw new FailureException(EnumMessageFailure.FEX00000);
            }
        }
    }

    private boolean isMissingRequiredValue(Object value) {
        if (value == null) {
            return true;
        }
        if (value instanceof String && ((String) value).isBlank()) {
            return true;
        }
        return value instanceof MultiValue && ((MultiValue<?>) value).isEmpty();
    }

    /**
     * Declared fields from this class through superclasses up to (but not including) {@link BaseRequest},
     * then {@link BaseRequest}'s own fields — same traversal order as {@code StructureBuilder} for request DTOs.
     */
    private List<Field> collectDeclaredFieldsWithHierarchy() {
        List<Field> fields = new ArrayList<>();
        for (Class<?> c = this.getClass(); c != null && c != Object.class; c = c.getSuperclass()) {
            for (Field field : c.getDeclaredFields()) {
                fields.add(field);
            }
        }
        return fields;
    }

    private void validateType(BaseFieldAnnotation annotation, Object value) {

        EnumTypeData type = annotation.type();

        if (type.supportsMultiValue() && value instanceof MultiValue) {
            validateMultiValueItems(annotation, (MultiValue<?>) value);
            return;
        }

        validateScalarType(annotation, value);
    }

    private void validateMultiValueItems(BaseFieldAnnotation annotation, MultiValue<?> multi) {
        EnumTypeData type = annotation.type();
        String fieldName = annotation.fieldName().name();

        if (multi.isEmpty()) {
            throw new FailureException(EnumMessageFailure.FEX00026, fieldName);
        }

        for (Object item : multi.values()) {
            if (item == null || item instanceof Map) {
                throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
            }
            validateScalarType(annotation, item);
        }
    }

    private void validateScalarType(BaseFieldAnnotation annotation, Object value) {

        EnumTypeData type = annotation.type();
        String fieldName = annotation.fieldName().name();

        switch (type) {

            case STRING: {
                if (!(value instanceof String)) {
                    throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
                }
                break;
            }

            case INTEGER: {
                if (!(value instanceof Integer)) {
                    throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
                }
                break;
            }

            case LONG: {
                if (!(value instanceof Long)) {
                    throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
                }
                break;
            }

            case BOOLEAN: {
                if (!(value instanceof Boolean)) {
                    throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
                }
                break;
            }

            case DECIMAL: {
                if (!(value instanceof Number)) {
                    throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
                }
                break;
            }

            case ENUM: {

                if (!(value instanceof String)) {
                    throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
                }

                Class<?> clazz = annotation.enumClass();

                if (clazz.equals(Void.class)) {
                    break;
                }

                String strValue = ((String) value).toUpperCase();
                Object[] constants = clazz.getEnumConstants();

                boolean isValid = false;
                StringBuilder allowedValues = new StringBuilder();

                for (Object constant : constants) {

                    String enumName = ((Enum<?>) constant).name();

                    if (enumName.equals(strValue)) {
                        isValid = true;
                    }

                    if (allowedValues.length() > 0) {
                        allowedValues.append(", ");
                    }

                    allowedValues.append(enumName);
                }

                if (!isValid) {
                    throw new FailureException(EnumMessageFailure.FEX00025, fieldName, allowedValues.toString());
                }

                break;
            }

            case TIMESTAMP: {

                if (!(value instanceof String)) {
                    throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
                }

                String strValue = (String) value;

                if (!SystemUtils.validateTimeStamp(strValue)) {
                    throw new FailureException(EnumMessageFailure.FEX00023, fieldName);
                }

                try {
                    LocalDateTime.parse(strValue, DateTimeFormatter.ISO_DATE_TIME);
                } catch (DateTimeParseException e) {
                    throw new FailureException(EnumMessageFailure.FEX00024, fieldName);
                }

                break;
            }

            case ARRAY: {
                if (!(value instanceof List<?>)) {
                    throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
                }
                if (((List<?>) value).isEmpty()) {
                    throw new FailureException(EnumMessageFailure.FEX00026, fieldName);
                }
                break;
            }

            default:
                break;
        }
    }

    private void validateLength(BaseFieldAnnotation annotation, Object value) {
        if (annotation.length() <= 0) {
            return;
        }

        if (value instanceof MultiValue) {
            for (Object item : ((MultiValue<?>) value).values()) {
                validateLengthValue(annotation, item);
            }
            return;
        }

        if (value instanceof List) {
            for (Object item : (List<?>) value) {
                validateLengthValue(annotation, item);
            }
            return;
        }

        validateLengthValue(annotation, value);
    }

    private void validateLengthValue(BaseFieldAnnotation annotation, Object value) {
        String valueStr = String.valueOf(value);

        if (value instanceof Number) {
            valueStr = valueStr.replace("-", "");
        }

        if (valueStr.length() > annotation.length()) {
            throw new FailureException(EnumMessageFailure.FEX00021, annotation.fieldName().name(), annotation.length());
        }
    }
}
