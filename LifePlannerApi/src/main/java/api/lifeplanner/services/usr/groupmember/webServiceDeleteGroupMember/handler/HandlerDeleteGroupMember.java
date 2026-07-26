package api.lifeplanner.services.usr.groupmember.webServiceDeleteGroupMember.handler;

import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.modules.GroupMemberUtils;
import api.lifeplanner.services.usr.groupmember.webServiceDeleteGroupMember.structures.RequestDeleteGroupMember;
import api.lifeplanner.services.usr.groupmember.webServiceDeleteGroupMember.structures.ResponseDeleteGroupMember;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: GroupMember
 * Description: Scopes lookup to the caller's group, validates OWNER/MANAGER permissions, blocks removal of the OWNER entry, and hard-deletes the row.
 */

@Service
public class HandlerDeleteGroupMember {

    private final GroupMemberDao groupMemberDao;

    public HandlerDeleteGroupMember(GroupMemberDao groupMemberDao) {
        this.groupMemberDao = groupMemberDao;
    }

    @Transactional
    public ResponseDeleteGroupMember execute(RequestDeleteGroupMember request, User caller) {

        GroupMember member = GroupMemberUtils.resolveMemberInScope(request.getId(), caller, groupMemberDao);

        if (member.getRole() == EnumGroupMemberRole.OWNER) {
            throw new OperationException(EnumMessageOperation.OEX00028);
        }

        GroupMemberUtils.assertManagementRole(caller, member, groupMemberDao);

        groupMemberDao.delete(member);
        return new ResponseDeleteGroupMember(member);
    }
}
