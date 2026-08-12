package api.lifeplanner.shared.utils.modules;

import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.shared.enums.modules.usr.EnumUserRole;
import api.lifeplanner.shared.exceptions.types.OperationException;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: Static utility methods for GroupMember scope resolution and permission validation.
 */
public final class GroupMemberUtils {

    private GroupMemberUtils() { }

    /**
     * Loads a GroupMember by id and ensures it belongs to the caller's group.
     * ADMINs may access any member. Non-admins receive OEX00027 if the member
     * exists but is in a different group, avoiding resource enumeration.
     */
    public static GroupMember resolveMemberInScope(Long memberId, User caller, GroupMemberDao groupMemberDao) {
        GroupMember member = groupMemberDao.findById(memberId)
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00027));

        if (caller.getRole() == EnumUserRole.ADMIN) {
            return member;
        }

        Long callerGroupId = groupMemberDao.findByUserId(caller.getId())
            .map(m -> m.getGroup().getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00027));

        if (!member.getGroup().getId().equals(callerGroupId)) {
            throw new OperationException(EnumMessageOperation.OEX00027);
        }

        return member;
    }

    /**
     * Returns the caller's effective role (OWNER or MANAGER) in the given group.
     * ADMINs are treated as OWNER. Throws OEX00024 if the caller has no management rights.
     */
    public static EnumGroupMemberRole resolveCallerRole(User caller, Long groupId, GroupMemberDao groupMemberDao) {
        if (caller.getRole() == EnumUserRole.ADMIN) {
            return EnumGroupMemberRole.OWNER;
        }

        return groupMemberDao.findByGroupIdAndUserId(groupId, caller.getId())
            .filter(m -> m.getRole() == EnumGroupMemberRole.OWNER || m.getRole() == EnumGroupMemberRole.MANAGER)
            .map(GroupMember::getRole)
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00024));
    }

    /**
     * Throws OEX00024 if the caller does not hold OWNER or MANAGER in the target member's group.
     */
    public static void assertManagementRole(User caller, GroupMember targetMember, GroupMemberDao groupMemberDao) {
        if (caller.getRole() == EnumUserRole.ADMIN) {
            return;
        }

        Long groupId = targetMember.getGroup().getId();
        boolean hasAccess = groupMemberDao.findByGroupIdAndUserId(groupId, caller.getId())
            .map(m -> m.getRole() == EnumGroupMemberRole.OWNER || m.getRole() == EnumGroupMemberRole.MANAGER)
            .orElse(false);

        if (!hasAccess) {
            throw new OperationException(EnumMessageOperation.OEX00024);
        }
    }
}
