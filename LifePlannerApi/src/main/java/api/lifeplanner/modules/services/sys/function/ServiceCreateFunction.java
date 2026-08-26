package api.lifeplanner.modules.services.sys.function;

import api.lifeplanner.models.dao.modules.sys.FunctionDao;
import api.lifeplanner.models.entities.modules.sys.Function;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.sys.function.post.structures.RequestPostFunction;
import api.lifeplanner.modules.endpoints.sys.function.post.structures.ResponsePostFunction;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.usr.EnumUserRole;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.functions.core.FunctionDefinition;
import api.lifeplanner.shared.functions.core.FunctionRegistry;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Function
 * Description: Business service that upserts function catalog rows from annotated module mappers (all definitions or a single code).
 */

@Service
public class ServiceCreateFunction {

    private final FunctionDao functionDao;

    public ServiceCreateFunction(FunctionDao functionDao) {
        this.functionDao = functionDao;
    }

    @Transactional
    public List<ResponsePostFunction> execute(RequestPostFunction request, User caller) {

        if (caller.getRole() != EnumUserRole.ADMIN) {
            throw new OperationException(EnumMessageOperation.OEX00060);
        }

        List<FunctionDefinition> definitions = resolveDefinitions(request);
        List<ResponsePostFunction> response = new ArrayList<>();

        for (FunctionDefinition definition : definitions) {
            Function function = functionDao.findByCode(definition.code())
                .orElseGet(Function::new);

            function.setCode(definition.code());
            function.setName(definition.name());
            function.setDescription(definition.description());
            function.setHttpMethod(definition.httpMethod());
            function.setEntity(definition.entity());
            function.setModule(definition.module());

            functionDao.save(function);
            response.add(new ResponsePostFunction(function));
        }

        return response;
    }

    private List<FunctionDefinition> resolveDefinitions(RequestPostFunction request) {
        String code = request.getCode();
        if (code == null || code.isBlank()) {
            return FunctionRegistry.all();
        }

        String normalizedCode = code.trim();
        return FunctionRegistry.findByCode(normalizedCode)
            .map(List::of)
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00059, normalizedCode));
    }
}
