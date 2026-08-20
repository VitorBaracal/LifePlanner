package api.lifeplanner.modules.endpoints.usr.groupMember.delete.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.usr.groupMember.ServiceDeleteGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.delete.structures.RequestDeleteGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.delete.structures.ResponseDeleteGroupMember;
import org.springframework.stereotype.Service;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: GroupMember
 * Description: Event handler for DELETE GroupMember (Usr) endpoint. Delegates delete rules to {@link ServiceDeleteGroupMember}.
 */

@Service
public class HandlerDeleteGroupMember {

    private final ServiceDeleteGroupMember serviceDeleteGroupMember;

    public HandlerDeleteGroupMember(ServiceDeleteGroupMember serviceDeleteGroupMember) {
        this.serviceDeleteGroupMember = serviceDeleteGroupMember;
    }

    public ResponseDeleteGroupMember execute(RequestDeleteGroupMember request, User caller) {
        return serviceDeleteGroupMember.execute(request, caller);
    }
}
