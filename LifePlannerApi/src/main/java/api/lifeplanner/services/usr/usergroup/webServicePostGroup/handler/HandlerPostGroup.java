package api.lifeplanner.services.usr.usergroup.webServicePostGroup.handler;

import api.lifeplanner.models.dao.modules.usr.GroupDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.models.enums.modules.usr.EnumUserPlan;
import api.lifeplanner.models.enums.modules.usr.EnumUserRole;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.usr.usergroup.webServicePostGroup.structures.RequestPostGroup;
import api.lifeplanner.services.usr.usergroup.webServicePostGroup.structures.ResponsePostGroup;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Event handler for POST Group (Usr) endpoint. Validates that the caller has an ENTERPRISE plan and does not already belong to a group (one group per user), then persists the Group and registers the caller as OWNER via {@link GroupMemberDao}.
 */

@Service
public class HandlerPostGroup {

    private final GroupDao groupDao;
    private final GroupMemberDao groupMemberDao;

    public HandlerPostGroup(GroupDao groupDao, GroupMemberDao groupMemberDao) {
        this.groupDao = groupDao;
        this.groupMemberDao = groupMemberDao;
    }

    @Transactional
    public ResponsePostGroup execute(RequestPostGroup request, User caller) {

        if (caller.getRole() != EnumUserRole.ADMIN && caller.getPlan() != EnumUserPlan.ENTERPRISE) {
            throw new OperationException(EnumMessageOperation.OEX00022);
        }

        if (groupMemberDao.existsByUserId(caller.getId())) {
            throw new OperationException(EnumMessageOperation.OEX00029);
        }

        Group group = new Group(request.getName());
        groupDao.save(group);

        GroupMember ownerMembership = new GroupMember(group, caller, EnumGroupMemberRole.OWNER);
        groupMemberDao.save(ownerMembership);

        return new ResponsePostGroup(group);
    }
}
