package api.lifeplanner.shared.structures.filters;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.shared.exceptions.types.FailureException;
import api.lifeplanner.shared.structures.base.BaseRequest;
import api.lifeplanner.shared.utils.shared.FieldTypeConverter;
import jakarta.servlet.http.HttpServletRequest;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Created at: 31/07/2026
 * Author: Vitor Guimarães TI
 * Description: Resolves GET list request DTOs from JSON body or flat query-string parameters (not both).
 * Multi-value filters accept comma-separated values and/or repeated query keys ({@code status=A&status=B}).
 */

public final class RequestQueryBinder {

    private static final String STRUCTURE_PARAM = "structure";
    private static final String CURRENT_PAGE_PARAM = "currentPage";
    private static final String RECORDS_PER_PAGE_PARAM = "recordsPerPage";

    private RequestQueryBinder() { }

    /**
     * Uses the JSON body when present, otherwise binds filters/pagination from the query string.
     * Throws if both body and filter/pagination query params are present ({@code structure} is ignored).
     */
    public static <T extends BaseRequest> T resolve(Class<T> type, HttpServletRequest httpRequest, T body) {
        boolean hasQueryFilters = hasFilterOrPaginationParams(type, httpRequest);

        if (body != null && hasQueryFilters) {
            throw new FailureException(EnumMessageFailure.FEX00027);
        }
        if (body == null) {
            return fromQuery(type, httpRequest);
        }
        return body;
    }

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

    private static boolean hasFilterOrPaginationParams(Class<? extends BaseRequest> type, HttpServletRequest request) {
        Set<String> allowedFilterParams = collectFilterParamNames(type);

        Enumeration<String> parameterNames = request.getParameterNames();
        while (parameterNames.hasMoreElements()) {
            String paramName = parameterNames.nextElement();
            if (STRUCTURE_PARAM.equals(paramName)) {
                continue;
            }
            if (CURRENT_PAGE_PARAM.equals(paramName) || RECORDS_PER_PAGE_PARAM.equals(paramName)) {
                return true;
            }
            if (allowedFilterParams.contains(paramName)) {
                return true;
            }
        }
        return false;
    }

    private static Set<String> collectFilterParamNames(Class<? extends BaseRequest> type) {
        Set<String> names = new HashSet<>();
        for (Field field : collectAnnotatedFields(type)) {
            names.add(field.getAnnotation(BaseFieldAnnotation.class).fieldName().getValue());
        }
        return names;
    }

    private static void applyAnnotatedFields(BaseRequest dto, HttpServletRequest request)
        throws IllegalAccessException {

        for (Field field : collectAnnotatedFields(dto.getClass())) {
            BaseFieldAnnotation annotation = field.getAnnotation(BaseFieldAnnotation.class);
            String paramName = annotation.fieldName().getValue();

            if (STRUCTURE_PARAM.equals(paramName)) {
                continue;
            }

            Object converted;

            if (MultiValue.class.isAssignableFrom(field.getType()) && annotation.type().supportsMultiValue()) {
                String[] rawValues = request.getParameterValues(paramName);
                if (rawValues == null || rawValues.length == 0) {
                    continue;
                }
                converted = FieldTypeConverter.fromQueryValues(annotation, rawValues);
            } else {
                String rawValue = request.getParameter(paramName);
                if (rawValue == null || rawValue.isBlank()) {
                    continue;
                }
                converted = FieldTypeConverter.fromString(annotation, rawValue.trim());
            }

            field.setAccessible(true);
            field.set(dto, converted);
        }
    }

    private static void applyPagination(BaseRequest dto, HttpServletRequest request) {
        String currentPage = request.getParameter(CURRENT_PAGE_PARAM);
        if (currentPage != null && !currentPage.isBlank()) {
            dto.getPagination().setCurrentPage(
                FieldTypeConverter.parseInteger(CURRENT_PAGE_PARAM, currentPage.trim())
            );
        }

        String recordsPerPage = request.getParameter(RECORDS_PER_PAGE_PARAM);
        if (recordsPerPage != null && !recordsPerPage.isBlank()) {
            dto.getPagination().setRecordsPerPage(
                FieldTypeConverter.parseInteger(RECORDS_PER_PAGE_PARAM, recordsPerPage.trim())
            );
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
