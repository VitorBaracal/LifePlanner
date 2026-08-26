package api.lifeplanner.modules.endpoints.usr.userFunction.post.handler;

import api.lifeplanner.modules.endpoints.usr.userFunction.post.structures.RequestPostUserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.post.structures.ResponsePostUserFunction;
import api.lifeplanner.modules.services.usr.userFunction.ServiceCreateUserFunction;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Description: Event handler for POST UserFunction (Usr) endpoint. Delegates create rules to {@link ServiceCreateUserFunction}.
 */

@Service
public class HandlerPostUserFunction {

    private final ServiceCreateUserFunction serviceCreateUserFunction;

    public HandlerPostUserFunction(ServiceCreateUserFunction serviceCreateUserFunction) {
        this.serviceCreateUserFunction = serviceCreateUserFunction;
    }

    public List<ResponsePostUserFunction> execute(RequestPostUserFunction request) {
        return serviceCreateUserFunction.execute(request);
    }
}
