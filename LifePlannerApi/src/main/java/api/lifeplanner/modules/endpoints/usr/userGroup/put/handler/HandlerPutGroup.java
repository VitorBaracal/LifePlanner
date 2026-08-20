package api.lifeplanner.modules.endpoints.usr.userGroup.put.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.usr.userGroup.ServiceUpdateGroup;
import api.lifeplanner.modules.endpoints.usr.userGroup.put.structures.RequestPutGroup;
import api.lifeplanner.modules.endpoints.usr.userGroup.put.structures.ResponsePutGroup;
import org.springframework.stereotype.Service;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Event handler for PUT Group (Usr) endpoint. Delegates update rules to {@link ServiceUpdateGroup}.
 */

@Service
public class HandlerPutGroup {

    private final ServiceUpdateGroup serviceUpdateGroup;

    public HandlerPutGroup(ServiceUpdateGroup serviceUpdateGroup) {
        this.serviceUpdateGroup = serviceUpdateGroup;
    }

    public ResponsePutGroup execute(RequestPutGroup request, User caller) {
        return serviceUpdateGroup.execute(request, caller);
    }
}
