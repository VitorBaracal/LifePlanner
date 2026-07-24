package api.lifeplanner.models.structures.base;

import api.lifeplanner.models.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.models.exceptions.types.FailureException;
import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.structures.pagination.PaginationRequest;
import api.lifeplanner.models.utils.shared.SystemUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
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
                    if (value == null || (value instanceof String && ((String) value).isBlank())) {
                        throw new FailureException(EnumMessageFailure.FEX00020, annotation.fieldName().getValue());
                    }
                }

                if (value != null) {

                    validateType(annotation, value);

                    if (annotation.length() > 0) {

                        String valueStr = String.valueOf(value);

                        if (value instanceof Number) {
                            valueStr = valueStr.replace("-", "");
                        }

                        if (valueStr.length() > annotation.length()) {
                            throw new FailureException(EnumMessageFailure.FEX00021, annotation.fieldName().getValue(), annotation.length());
                        }
                    }
                }

            } catch (IllegalAccessException e) {
                throw new FailureException(EnumMessageFailure.FEX00000);
            }
        }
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
        String fieldName = annotation.fieldName().getValue();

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

            case DECIMAL: {
                if (!(value instanceof Number)) {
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

            case DATE: {
                if (!(value instanceof String)) {
                    throw new FailureException(EnumMessageFailure.FEX00022, fieldName, type.name());
                }
                try {
                    LocalDate.parse((String) value, DateTimeFormatter.ISO_LOCAL_DATE);
                } catch (DateTimeParseException e) {
                    throw new FailureException(EnumMessageFailure.FEX00024, fieldName);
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
}