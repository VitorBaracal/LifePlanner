package api.lifeplanner.shared.functions.core;

import api.lifeplanner.shared.functions.modules.FinanceManagerFunctionMapper;
import api.lifeplanner.shared.functions.modules.SystemFunctionMapper;
import api.lifeplanner.shared.functions.modules.TaskManagerFunctionMapper;
import api.lifeplanner.shared.functions.modules.UserManagerFunctionMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Description: Aggregates function catalog definitions from module mapper classes.
 */

public final class FunctionRegistry {

    private static final List<Class<?>> MAPPER_CLASSES = List.of(
        SystemFunctionMapper.class,
        UserManagerFunctionMapper.class,
        TaskManagerFunctionMapper.class,
        FinanceManagerFunctionMapper.class
    );

    private FunctionRegistry() { }

    public static List<FunctionDefinition> all() {
        List<FunctionDefinition> definitions = new ArrayList<>();
        for (Class<?> mapperClass : MAPPER_CLASSES) {
            definitions.addAll(FunctionCatalogReader.read(mapperClass));
        }
        return List.copyOf(definitions);
    }

    public static Optional<FunctionDefinition> findByCode(String code) {
        return all().stream()
            .filter(definition -> definition.code().equals(code))
            .findFirst();
    }
}
