package api.lifeplanner.modules.endpoints.usr.groupMember.put.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.usr.groupMember.ServiceUpdateGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.put.structures.RequestPutGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.put.structures.ResponsePutGroupMember;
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
