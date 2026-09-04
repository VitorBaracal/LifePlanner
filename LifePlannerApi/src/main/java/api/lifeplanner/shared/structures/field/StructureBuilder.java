package api.lifeplanner.shared.structures.field;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.modules.usr.EnumUserRole;
import api.lifeplanner.shared.structures.filters.BaseFilters;
import api.lifeplanner.shared.structures.filters.MultiValue;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Created at: 09/03/2026
 * Author: Vitor Guimarães TI
 * Description: Utility class responsible for building a standardized API response structure when ?structure=true is applied in the endpoint request.
 */

public final class StructureBuilder {

    private StructureBuilder() { }

    /**
     * Field metadata for {@code ?structure=true}: entity-specific query parameters vs shared {@link BaseFilters} date axis fields.
     */
    public record GroupedStructure(List<Map<String, Object>> entityFilters, List<Map<String, Object>> dateFilters) {
    }

    /**
     * Builds grouped field metadata for the request DTO hierarchy, filtered by {@link api.lifeplanner.shared.enums.api.EnumFieldVisibility}.
     *
     * @param viewerRole authenticated caller role, or {@code null} when unavailable (non-{@code ALL} fields are hidden)
     */
    public static GroupedStructure buildGrouped(Class<?> clazz, EnumUserRole viewerRole) {

        List<Map<String, Object>> entityFilters = new ArrayList<>();
        List<Map<String, Object>> dateFilters = new ArrayList<>();

        for (Field field : collectAnnotatedFields(clazz)) {
            BaseFieldAnnotation annotation = field.getAnnotation(BaseFieldAnnotation.class);
            if (!annotation.visibility().visibleFor(viewerRole)) {
                continue;
            }

            Map<String, Object> descriptor = buildFieldDescriptor(field);
            if (BaseFilters.class.equals(field.getDeclaringClass())) {
                dateFilters.add(descriptor);
            } else {
                entityFilters.add(descriptor);
            }
        }

        return new GroupedStructure(entityFilters, dateFilters);
    }

    private static Map<String, Object> buildFieldDescriptor(Field field) {

        BaseFieldAnnotation annotation = field.getAnnotation(BaseFieldAnnotation.class);

        Map<String, Object> fieldDescriptor = new LinkedHashMap<>();

        fieldDescriptor.put("name", annotation.fieldName().getValue());
        fieldDescriptor.put("type", annotation.type());
        fieldDescriptor.put("required", annotation.required());
        fieldDescriptor.put("length", annotation.length());

        if (MultiValue.class.isAssignableFrom(field.getType()) && annotation.type().supportsMultiValue()) {
            fieldDescriptor.put("multiValue", true);
        }

        if (annotation.type() == EnumTypeData.ENUM) {
            Class<?> enumClass = annotation.enumClass();
            if (!enumClass.equals(Void.class) && enumClass.isEnum()) {
                Object[] constants = enumClass.getEnumConstants();
                List<String> alternatives = new ArrayList<>(constants.length);
                for (Object constant : constants) {
                    alternatives.add(((Enum<?>) constant).name());
                }
                fieldDescriptor.put("alternatives", alternatives);
            }
        }

        fieldDescriptor.put("description", annotation.description());

        return fieldDescriptor;
    }

    /**
     * Subclass fields first (declaration order), then superclass annotated fields.
     */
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
