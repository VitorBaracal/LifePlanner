package api.lifeplanner.services.usr.groupmember.webServicePostGroupMember.handler;

import api.lifeplanner.models.dao.modules.usr.GroupDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.modules.GroupMemberUtils;
import api.lifeplanner.services.usr.groupmember.webServicePostGroupMember.structures.RequestPostGroupMember;
import api.lifeplanner.services.usr.groupmember.webServicePostGroupMember.structures.ResponsePostGroupMember;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: GroupMember
 * Description: Validates caller permissions (OWNER or MANAGER), ensures the target user is not already in a group, and creates the membership. OWNER role may not be assigned.
 */

@Service
public class HandlerPostGroupMember {

    private final GroupDao groupDao;
    private final GroupMemberDao groupMemberDao;
    private final UserDao userDao;

    public HandlerPostGroupMember(GroupDao groupDao, GroupMemberDao groupMemberDao, UserDao userDao) {
        this.groupDao = groupDao;
        this.groupMemberDao = groupMemberDao;
        this.userDao = userDao;
    }

    @Transactional
    public ResponsePostGroupMember execute(RequestPostGroupMember request, User caller) {

        Group group = groupDao.findById(request.getGroupId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00020));

        EnumGroupMemberRole callerRole = GroupMemberUtils.resolveCallerRole(caller, group.getId(), groupMemberDao);

        User targetUser = userDao.findById(request.getUserId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00004));

        if (groupMemberDao.existsByUserId(targetUser.getId())) {
            throw new OperationException(EnumMessageOperation.OEX00025);
        }

        EnumGroupMemberRole assignedRole = EnumGroupMemberRole.MEMBER;
        if (request.getRole() != null) {
            assignedRole = EnumGroupMemberRole.valueOf(request.getRole());
        }

        if (assignedRole == EnumGroupMemberRole.OWNER) {
            throw new OperationException(EnumMessageOperation.OEX00026);
        }

        if (callerRole == EnumGroupMemberRole.MANAGER && assignedRole != EnumGroupMemberRole.MEMBER) {
            throw new OperationException(EnumMessageOperation.OEX00024);
        }

        GroupMember member = new GroupMember(group, targetUser, assignedRole);
        groupMemberDao.save(member);
        return new ResponsePostGroupMember(member);
    }
}
