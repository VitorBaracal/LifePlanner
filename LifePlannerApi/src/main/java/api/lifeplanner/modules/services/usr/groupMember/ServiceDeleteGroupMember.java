package api.lifeplanner.modules.services.usr.groupMember;

import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.usr.groupMember.delete.structures.RequestDeleteGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.delete.structures.ResponseDeleteGroupMember;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.utils.modules.GroupMemberUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: GroupMember
 * Description: Business service that removes a group membership after permission checks.
 */

@Service
public class ServiceDeleteGroupMember {

    private final GroupMemberDao groupMemberDao;

    public ServiceDeleteGroupMember(GroupMemberDao groupMemberDao) {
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
