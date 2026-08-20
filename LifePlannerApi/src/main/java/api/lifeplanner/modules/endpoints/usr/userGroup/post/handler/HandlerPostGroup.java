package api.lifeplanner.modules.endpoints.usr.userGroup.post.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.usr.userGroup.ServiceCreateGroup;
import api.lifeplanner.modules.endpoints.usr.userGroup.post.structures.RequestPostGroup;
import api.lifeplanner.modules.endpoints.usr.userGroup.post.structures.ResponsePostGroup;
import org.springframework.stereotype.Service;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Event handler for POST Group (Usr) endpoint. Delegates create rules to {@link ServiceCreateGroup}.
 */

@Service
public class HandlerPostGroup {

    private final ServiceCreateGroup serviceCreateGroup;

    public HandlerPostGroup(ServiceCreateGroup serviceCreateGroup) {
        this.serviceCreateGroup = serviceCreateGroup;
    }

    public ResponsePostGroup execute(RequestPostGroup request, User caller) {
        return serviceCreateGroup.execute(request, caller);
    }
}
