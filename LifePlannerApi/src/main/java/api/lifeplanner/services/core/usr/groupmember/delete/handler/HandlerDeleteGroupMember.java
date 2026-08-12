package api.lifeplanner.services.core.usr.groupmember.delete.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.usr.groupmember.ServiceDeleteGroupMember;
import api.lifeplanner.services.core.usr.groupmember.delete.structures.RequestDeleteGroupMember;
import api.lifeplanner.services.core.usr.groupmember.delete.structures.ResponseDeleteGroupMember;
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
