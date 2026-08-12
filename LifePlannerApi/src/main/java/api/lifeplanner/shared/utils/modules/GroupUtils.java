package api.lifeplanner.shared.utils.modules;

import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.shared.enums.modules.usr.EnumUserRole;
import api.lifeplanner.shared.exceptions.types.OperationException;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: Static utility methods for Group access control and permission validation.
 */
public final class GroupUtils {

    private GroupUtils() { }

    /**
     * Throws OEX00021 if the caller is not the group OWNER or a system ADMIN.
     */
    public static void assertGroupAccess(User caller, Group group, GroupMemberDao groupMemberDao) {
        if (caller.getRole() == EnumUserRole.ADMIN) {
            return;
        }

        boolean isOwner = groupMemberDao
            .findByGroupIdAndRole(group.getId(), EnumGroupMemberRole.OWNER)
            .map(member -> member.getUser().getId().equals(caller.getId()))
            .orElse(false);

        if (!isOwner) {
            throw new OperationException(EnumMessageOperation.OEX00021);
        }
    }
}
