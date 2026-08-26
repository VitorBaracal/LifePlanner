package api.lifeplanner.modules.endpoints.sys.function.post.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.sys.function.post.structures.RequestPostFunction;
import api.lifeplanner.modules.endpoints.sys.function.post.structures.ResponsePostFunction;
import api.lifeplanner.modules.services.sys.function.ServiceCreateFunction;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Function
 * Description: Event handler for POST Function (Sys) endpoint. Delegates catalog sync rules to {@link ServiceCreateFunction}.
 */

@Service
public class HandlerPostFunction {

    private final ServiceCreateFunction serviceCreateFunction;

    public HandlerPostFunction(ServiceCreateFunction serviceCreateFunction) {
        this.serviceCreateFunction = serviceCreateFunction;
    }

    public List<ResponsePostFunction> execute(RequestPostFunction request, User caller) {
        return serviceCreateFunction.execute(request, caller);
    }
}
