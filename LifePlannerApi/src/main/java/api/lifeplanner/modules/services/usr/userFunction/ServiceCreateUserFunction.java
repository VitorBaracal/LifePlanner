package api.lifeplanner.modules.services.usr.userFunction;

import api.lifeplanner.models.dao.modules.sys.FunctionDao;
import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.dao.modules.usr.UserFunctionDao;
import api.lifeplanner.models.entities.modules.sys.Function;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.entities.modules.usr.UserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.post.structures.RequestPostUserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.post.structures.ResponsePostUserFunction;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Description: Business service that links a user to one or more functions, skipping already linked pairs.
 */

@Service
public class ServiceCreateUserFunction {

    private final UserDao userDao;
    private final FunctionDao functionDao;
    private final UserFunctionDao userFunctionDao;

    public ServiceCreateUserFunction(UserDao userDao, FunctionDao functionDao, UserFunctionDao userFunctionDao) {
        this.userDao = userDao;
        this.functionDao = functionDao;
        this.userFunctionDao = userFunctionDao;
    }

    @Transactional
    public List<ResponsePostUserFunction> execute(RequestPostUserFunction request) {

        User user = userDao.findById(request.getUser())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00004));

        List<ResponsePostUserFunction> response = new ArrayList<>();

        for (Long functionId : request.getFunctions()) {

            Function function = functionDao.findById(functionId)
                .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00061, functionId));

            if (userFunctionDao.existsByUserIdAndFunctionId(user.getId(), function.getId())) {
                continue;
            }

            UserFunction userFunction = new UserFunction(user, function);
            userFunctionDao.save(userFunction);

            response.add(new ResponsePostUserFunction(userFunction));
        }

        if (response.isEmpty()) {
            throw new OperationException(EnumMessageOperation.OEX00062);
        }

        return response;
    }
}
