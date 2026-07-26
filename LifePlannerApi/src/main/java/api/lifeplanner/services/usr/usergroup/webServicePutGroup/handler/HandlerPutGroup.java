package api.lifeplanner.services.usr.usergroup.webServicePutGroup.handler;

import api.lifeplanner.models.dao.modules.usr.GroupDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.modules.GroupUtils;
import api.lifeplanner.services.usr.usergroup.webServicePutGroup.structures.RequestPutGroup;
import api.lifeplanner.services.usr.usergroup.webServicePutGroup.structures.ResponsePutGroup;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Loads the group, validates OWNER or ADMIN access, applies changes and persists them.
 */
@Service
public class HandlerPutGroup {

    private final GroupDao groupDao;
    private final GroupMemberDao groupMemberDao;

    public HandlerPutGroup(GroupDao groupDao, GroupMemberDao groupMemberDao) {
        this.groupDao = groupDao;
        this.groupMemberDao = groupMemberDao;
    }

    @Transactional
    public ResponsePutGroup execute(RequestPutGroup request, User caller) {

        Group group = groupDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00020));

        GroupUtils.assertGroupAccess(caller, group, groupMemberDao);

        if (request.getName() != null) {
            if (groupDao.existsByNameAndIdNot(request.getName(), group.getId())) {
                throw new OperationException(EnumMessageOperation.OEX00013);
            }
            group.setName(request.getName());
        }

        if (request.getStatus() != null) {
            group.setStatus(EnumUserStatus.valueOf(request.getStatus()));
        }

        groupDao.save(group);
        return new ResponsePutGroup(group);
    }
}
