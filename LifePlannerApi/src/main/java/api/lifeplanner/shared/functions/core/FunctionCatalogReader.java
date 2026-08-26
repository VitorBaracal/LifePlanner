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
            module
        );
    }

    private static String codeFrom(String endpoint) {
        if (!endpoint.startsWith(EnumTypeEndpoint.ENDPOINT_PREFIX)) {
            throw new IllegalArgumentException("Function endpoint must start with " + EnumTypeEndpoint.ENDPOINT_PREFIX + ": " + endpoint);
        }
        return endpoint.substring(EnumTypeEndpoint.ENDPOINT_PREFIX.length());
    }
}
