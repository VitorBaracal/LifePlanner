package api.lifeplanner.services.core.usr.groupMember.post.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.usr.groupMember.ServiceCreateGroupMember;
import api.lifeplanner.services.core.usr.groupMember.post.structures.RequestPostGroupMember;
import api.lifeplanner.services.core.usr.groupMember.post.structures.ResponsePostGroupMember;
import org.springframework.stereotype.Service;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: GroupMember
 * Description: Event handler for POST GroupMember (Usr) endpoint. Delegates create rules to {@link ServiceCreateGroupMember}.
 */

@Service
public class HandlerPostGroupMember {

    private final ServiceCreateGroupMember serviceCreateGroupMember;

    public HandlerPostGroupMember(ServiceCreateGroupMember serviceCreateGroupMember) {
        this.serviceCreateGroupMember = serviceCreateGroupMember;
    }

    public ResponsePostGroupMember execute(RequestPostGroupMember request, User caller) {
        return serviceCreateGroupMember.execute(request, caller);
    }
}
