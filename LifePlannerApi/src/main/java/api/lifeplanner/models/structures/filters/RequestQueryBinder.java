package api.lifeplanner.models.structures.filters;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.models.exceptions.types.FailureException;
import api.lifeplanner.models.structures.base.BaseRequest;
import jakarta.servlet.http.HttpServletRequest;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Created at: 31/07/2026
 * Author: Vitor Guimarães TI
 * Description: Binds flat query-string parameters into GET list request DTOs when no JSON body is present.
 */

public final class RequestQueryBinder {

    private static final String STRUCTURE_PARAM = "structure";
    private static final String CURRENT_PAGE_PARAM = "currentPage";
    private static final String RECORDS_PER_PAGE_PARAM = "recordsPerPage";

    private RequestQueryBinder() { }

    public static <T extends BaseRequest> T fromQuery(Class<T> type, HttpServletRequest request) {
        try {
            T dto = type.getDeclaredConstructor().newInstance();
            applyAnnotatedFields(dto, request);
            applyPagination(dto, request);
            return dto;
        } catch (ReflectiveOperationException e) {
            throw new FailureException(EnumMessageFailure.FEX00000);
        }
    }

    private static void applyAnnotatedFields(BaseRequest dto, HttpServletRequest request)
        throws IllegalAccessException {

        for (Field field : collectAnnotatedFields(dto.getClass())) {
            BaseFieldAnnotation annotation = field.getAnnotation(BaseFieldAnnotation.class);
            String paramName = annotation.fieldName().getValue();

            if (STRUCTURE_PARAM.equals(paramName)) {
                continue;
            }

            String rawValue = request.getParameter(paramName);
            if (rawValue == null || rawValue.isBlank()) {
                continue;
            }

            Object converted = convertValue(annotation, rawValue.trim());
            field.setAccessible(true);
            field.set(dto, converted);
        }
    }

    private static void applyPagination(BaseRequest dto, HttpServletRequest request) {
        String currentPage = request.getParameter(CURRENT_PAGE_PARAM);
        if (currentPage != null && !currentPage.isBlank()) {
            dto.getPagination().setCurrentPage(parseInteger(CURRENT_PAGE_PARAM, currentPage.trim()));
        }

        String recordsPerPage = request.getParameter(RECORDS_PER_PAGE_PARAM);
        if (recordsPerPage != null && !recordsPerPage.isBlank()) {
            dto.getPagination().setRecordsPerPage(parseInteger(RECORDS_PER_PAGE_PARAM, recordsPerPage.trim()));
        }
    }

    private static Object convertValue(BaseFieldAnnotation annotation, String rawValue) {
        String fieldName = annotation.fieldName().name();
        EnumTypeData type = annotation.type();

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

    private static Long parseLong(String fieldName, String rawValue) {
        try {
            return Long.valueOf(rawValue);
        } catch (NumberFormatException e) {
            throw new FailureException(EnumMessageFailure.FEX00022, fieldName, EnumTypeData.LONG.name());
        }
    }

    private static Integer parseInteger(String fieldName, String rawValue) {
        try {
            return Integer.valueOf(rawValue);
        } catch (NumberFormatException e) {
            throw new FailureException(EnumMessageFailure.FEX00022, fieldName, EnumTypeData.INTEGER.name());
        }
    }

    private static List<Field> collectAnnotatedFields(Class<?> leafClass) {
        List<Field> fields = new ArrayList<>();
        for (Class<?> c = leafClass; c != null && c != Object.class; c = c.getSuperclass()) {
            for (Field field : c.getDeclaredFields()) {
                if (field.isAnnotationPresent(BaseFieldAnnotation.class)) {
                    fields.add(field);
                }
            }
        }
        return fields;
    }
}
