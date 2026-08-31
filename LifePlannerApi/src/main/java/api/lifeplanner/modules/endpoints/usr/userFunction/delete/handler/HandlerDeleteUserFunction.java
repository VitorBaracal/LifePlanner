package api.lifeplanner.modules.endpoints.usr.userFunction.delete.handler;

import api.lifeplanner.modules.endpoints.usr.userFunction.delete.structures.RequestDeleteUserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.delete.structures.ResponseDeleteUserFunction;
import api.lifeplanner.modules.services.usr.userFunction.ServiceDeleteUserFunction;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Description: Event handler for DELETE UserFunction (Usr) endpoint. Delegates delete rules to {@link ServiceDeleteUserFunction}.
 */

@Service
public class HandlerDeleteUserFunction {

    private final ServiceDeleteUserFunction serviceDeleteUserFunction;

    public HandlerDeleteUserFunction(ServiceDeleteUserFunction serviceDeleteUserFunction) {
        this.serviceDeleteUserFunction = serviceDeleteUserFunction;
    }

    public List<ResponseDeleteUserFunction> execute(RequestDeleteUserFunction request) {
        return serviceDeleteUserFunction.execute(request);
    }
}
