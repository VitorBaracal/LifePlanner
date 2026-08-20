package api.lifeplanner.modules.services.usr.userGroup;

import api.lifeplanner.models.dao.modules.usr.GroupDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.usr.userGroup.delete.structures.RequestDeleteGroup;
import api.lifeplanner.modules.endpoints.usr.userGroup.delete.structures.ResponseDeleteGroup;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.utils.modules.GroupUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Business service that soft-deletes a group by setting status to INACTIVE.
 */

@Service
public class ServiceDeleteGroup {

    private final GroupDao groupDao;
    private final GroupMemberDao groupMemberDao;

    public ServiceDeleteGroup(GroupDao groupDao, GroupMemberDao groupMemberDao) {
        this.groupDao = groupDao;
        this.groupMemberDao = groupMemberDao;
    }

    @Transactional
    public ResponseDeleteGroup execute(RequestDeleteGroup request, User caller) {

        Group group = groupDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00020));

        GroupUtils.assertGroupAccess(caller, group, groupMemberDao);

        group.setStatus(EnumUserStatus.INACTIVE);
        groupDao.save(group);

        return new ResponseDeleteGroup(group);
    }
}
