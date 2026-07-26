package api.lifeplanner.services.usr.groupmember.webServicePutGroupMember.handler;

import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.models.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.modules.GroupMemberUtils;
import api.lifeplanner.services.usr.groupmember.webServicePutGroupMember.structures.RequestPutGroupMember;
import api.lifeplanner.services.usr.groupmember.webServicePutGroupMember.structures.ResponsePutGroupMember;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: GroupMember
 * Description: Scopes lookup to the caller's group, validates OWNER/MANAGER permissions, blocks editing the OWNER entry, then applies role and/or status changes.
 */

@Service
public class HandlerPutGroupMember {

    private final GroupMemberDao groupMemberDao;

    public HandlerPutGroupMember(GroupMemberDao groupMemberDao) {
        this.groupMemberDao = groupMemberDao;
    }

    @Transactional
    public ResponsePutGroupMember execute(RequestPutGroupMember request, User caller) {

        GroupMember member = GroupMemberUtils.resolveMemberInScope(request.getId(), caller, groupMemberDao);

        if (member.getRole() == EnumGroupMemberRole.OWNER) {
            throw new OperationException(EnumMessageOperation.OEX00028);
        }

        EnumGroupMemberRole callerRole = GroupMemberUtils.resolveCallerRole(caller, member.getGroup().getId(), groupMemberDao);

        if (request.getRole() != null) {
            EnumGroupMemberRole newRole = EnumGroupMemberRole.valueOf(request.getRole());
            if (newRole == EnumGroupMemberRole.OWNER) {
                throw new OperationException(EnumMessageOperation.OEX00026);
            }
            if (callerRole == EnumGroupMemberRole.MANAGER && newRole != EnumGroupMemberRole.MEMBER) {
                throw new OperationException(EnumMessageOperation.OEX00024);
            }
            member.setRole(newRole);
        }

        if (request.getStatus() != null) {
            member.setStatus(EnumUserStatus.valueOf(request.getStatus()));
        }

        groupMemberDao.save(member);
        return new ResponsePutGroupMember(member);
    }
}
