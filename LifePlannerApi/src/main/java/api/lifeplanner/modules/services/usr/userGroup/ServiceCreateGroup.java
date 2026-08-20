package api.lifeplanner.modules.services.usr.userGroup;

import api.lifeplanner.models.dao.modules.usr.GroupDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.usr.userGroup.post.structures.RequestPostGroup;
import api.lifeplanner.modules.endpoints.usr.userGroup.post.structures.ResponsePostGroup;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.shared.enums.modules.usr.EnumUserPlan;
import api.lifeplanner.shared.enums.modules.usr.EnumUserRole;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Business service that creates a group and registers the caller as OWNER.
 */

@Service
public class ServiceCreateGroup {

    private final GroupDao groupDao;
    private final GroupMemberDao groupMemberDao;

    public ServiceCreateGroup(GroupDao groupDao, GroupMemberDao groupMemberDao) {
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
