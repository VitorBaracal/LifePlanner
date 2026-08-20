package api.lifeplanner.modules.services.usr.userGroup;

import api.lifeplanner.models.dao.modules.usr.GroupDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.usr.userGroup.put.structures.RequestPutGroup;
import api.lifeplanner.modules.endpoints.usr.userGroup.put.structures.ResponsePutGroup;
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
 * Description: Business service that updates a group after OWNER or ADMIN access checks.
 */

@Service
public class ServiceUpdateGroup {

    private final GroupDao groupDao;
    private final GroupMemberDao groupMemberDao;

    public ServiceUpdateGroup(GroupDao groupDao, GroupMemberDao groupMemberDao) {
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
