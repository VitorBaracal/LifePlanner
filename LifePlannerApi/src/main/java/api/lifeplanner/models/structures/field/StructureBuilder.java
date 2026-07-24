package api.lifeplanner.models.structures.field;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.structures.filters.BaseFilters;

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
     *
     * @param entityFilters fields not declared on {@link BaseFilters} (typically the concrete GET request DTO)
     * @param dateFilters   fields declared on {@link BaseFilters} ({@code created_*}, {@code updated_*})
     */
    public record GroupedStructure(List<Map<String, Object>> entityFilters, List<Map<String, Object>> dateFilters) {
    }

    /**
     * Builds grouped field metadata: {@link GroupedStructure#entityFilters()} first (subclass declaration order),
     * then {@link GroupedStructure#dateFilters()} for fields declared directly on {@link BaseFilters}.
     */
    public static GroupedStructure buildGrouped(Class<?> clazz) {

        List<Map<String, Object>> entityFilters = new ArrayList<>();
        List<Map<String, Object>> dateFilters = new ArrayList<>();

        for (Field field : collectAnnotatedFields(clazz)) {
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
     * Subclass fields first (declaration order), then superclass annotated fields (e.g. {@link BaseFilters}, {@link api.lifeplanner.models.structures.base.BaseRequest}).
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
