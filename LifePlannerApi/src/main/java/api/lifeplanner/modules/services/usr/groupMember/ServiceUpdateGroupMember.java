package api.lifeplanner.modules.services.usr.groupMember;

import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.usr.groupMember.put.structures.RequestPutGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.put.structures.ResponsePutGroupMember;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.shared.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.utils.modules.GroupMemberUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: GroupMember
 * Description: Business service that updates a group membership role and/or status with permission checks.
 */

@Service
public class ServiceUpdateGroupMember {

    private final GroupMemberDao groupMemberDao;

    public ServiceUpdateGroupMember(GroupMemberDao groupMemberDao) {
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
