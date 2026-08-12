package api.lifeplanner.services.core.usr.usergroup.delete.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.usr.usergroup.ServiceDeleteGroup;
import api.lifeplanner.services.core.usr.usergroup.delete.structures.RequestDeleteGroup;
import api.lifeplanner.services.core.usr.usergroup.delete.structures.ResponseDeleteGroup;
import org.springframework.stereotype.Service;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Event handler for DELETE Group (Usr) endpoint. Delegates soft-delete rules to {@link ServiceDeleteGroup}.
 */

@Service
public class HandlerDeleteGroup {

    private final ServiceDeleteGroup serviceDeleteGroup;

    public HandlerDeleteGroup(ServiceDeleteGroup serviceDeleteGroup) {
        this.serviceDeleteGroup = serviceDeleteGroup;
    }

    public ResponseDeleteGroup execute(RequestDeleteGroup request, User caller) {
        return serviceDeleteGroup.execute(request, caller);
    }
}
