package api.lifeplanner.services.usr.usergroup.webServiceDeleteGroup.handler;

import api.lifeplanner.models.dao.modules.usr.GroupDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.modules.GroupUtils;
import api.lifeplanner.services.usr.usergroup.webServiceDeleteGroup.structures.RequestDeleteGroup;
import api.lifeplanner.services.usr.usergroup.webServiceDeleteGroup.structures.ResponseDeleteGroup;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Soft-deletes a group by setting status to INACTIVE. Only the OWNER or a system ADMIN may call this endpoint.
 */

@Service
public class HandlerDeleteGroup {

    private final GroupDao groupDao;
    private final GroupMemberDao groupMemberDao;

    public HandlerDeleteGroup(GroupDao groupDao, GroupMemberDao groupMemberDao) {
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
