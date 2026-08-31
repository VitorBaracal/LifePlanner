package api.lifeplanner.shared.functions.core;

import api.lifeplanner.shared.annotations.FunctionAnnotation;
import api.lifeplanner.shared.annotations.ModuleAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.enums.modules.sys.EnumModules;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Description: Reads {@link FunctionAnnotation} metadata from module mapper classes.
 */

public final class FunctionCatalogReader {

    private FunctionCatalogReader() { }

    public static List<FunctionDefinition> read(Class<?> mapperClass) {

        ModuleAnnotation catalog = mapperClass.getAnnotation(ModuleAnnotation.class);
        if (catalog == null) {
            throw new IllegalArgumentException("Mapper class must be annotated with @ModuleAnnotation: " + mapperClass.getName());
        }

        List<FunctionDefinition> definitions = new ArrayList<>();

        for (Field field : mapperClass.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                continue;
            }

            FunctionAnnotation annotation = field.getAnnotation(FunctionAnnotation.class);
            if (annotation == null) {
                continue;
            }

            definitions.add(toDefinition(annotation, catalog.module()));
        }

        return List.copyOf(definitions);
    }

    private static FunctionDefinition toDefinition(FunctionAnnotation annotation, EnumModules module) {
        return new FunctionDefinition(
            codeFrom(annotation.endpoint()),
            annotation.name(),
            annotation.description(),
            annotation.httpMethod(),
            annotation.entity(),
            module,
            annotation.adminOnly()
        );
    }

    private static String codeFrom(String endpoint) {
        String code = codeFromRequestUri(endpoint);
        if (code == null) {
            throw new IllegalArgumentException("Function endpoint must start with " + EnumTypeEndpoint.ENDPOINT_PREFIX + ": " + endpoint);
        }
        return code;
    }

    /**
     * Extracts the function code from a request URI or full endpoint path (e.g. {@code /api/v1/getTask} → {@code getTask}).
     */
    public static String codeFromRequestUri(String requestUri) {
        if (requestUri == null || !requestUri.startsWith(EnumTypeEndpoint.ENDPOINT_PREFIX)) {
            return null;
        }
        String code = requestUri.substring(EnumTypeEndpoint.ENDPOINT_PREFIX.length());
        if (code.isEmpty() || code.contains("/")) {
            return null;
        }
        return code;
    }
}
