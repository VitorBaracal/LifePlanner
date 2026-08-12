package api.lifeplanner.services.core.usr.groupmember.put.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.usr.groupmember.ServiceUpdateGroupMember;
import api.lifeplanner.services.core.usr.groupmember.put.structures.RequestPutGroupMember;
import api.lifeplanner.services.core.usr.groupmember.put.structures.ResponsePutGroupMember;
import org.springframework.stereotype.Service;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: GroupMember
 * Description: Event handler for PUT GroupMember (Usr) endpoint. Delegates update rules to {@link ServiceUpdateGroupMember}.
 */

@Service
public class HandlerPutGroupMember {

    private final ServiceUpdateGroupMember serviceUpdateGroupMember;

    public HandlerPutGroupMember(ServiceUpdateGroupMember serviceUpdateGroupMember) {
        this.serviceUpdateGroupMember = serviceUpdateGroupMember;
    }

    public ResponsePutGroupMember execute(RequestPutGroupMember request, User caller) {
        return serviceUpdateGroupMember.execute(request, caller);
    }
}
