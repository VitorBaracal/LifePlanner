package api.lifeplanner.middlewares.security;

import api.lifeplanner.models.dao.modules.usr.UserFunctionDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.usr.EnumUserRole;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.functions.core.FunctionDefinition;
import api.lifeplanner.shared.functions.core.FunctionRegistry;
import org.springframework.stereotype.Service;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Description: Validates whether an authenticated user may invoke a function-gated API endpoint.
 */

@Service
public class FunctionPermissionService {

    private final UserFunctionDao userFunctionDao;

    public FunctionPermissionService(UserFunctionDao userFunctionDao) {
        this.userFunctionDao = userFunctionDao;
    }

    /**
     * Ensures {@code caller} may access {@code functionCode}.
     * Role restrictions from the catalog mapper take precedence over {@code UserFunction} grants.
     */
    public void assertAccess(User caller, String functionCode) {
        FunctionDefinition definition = FunctionRegistry.findByCode(functionCode).orElse(null);
        if (definition == null) {
            return;
        }

        if (definition.adminOnly()) {
            if (caller.getRole() != EnumUserRole.ADMIN) {
                throw new OperationException(EnumMessageOperation.OEX00060);
            }
            return;
        }

        if (caller.getRole() == EnumUserRole.ADMIN) {
            return;
        }

        if (!userFunctionDao.existsByUserIdAndFunctionCode(caller.getId(), functionCode)) {
            throw new OperationException(EnumMessageOperation.OEX00064, functionCode);
        }
    }
}
