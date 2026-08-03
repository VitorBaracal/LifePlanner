package api.lifeplanner.services.usr.usergroup.webServiceGetGroup.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.usr.GroupDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.usr.EnumUserRole;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.usr.usergroup.webServiceGetGroup.structures.RequestGetGroup;
import api.lifeplanner.services.usr.usergroup.webServiceGetGroup.structures.ResponseGetGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Event handler for GET Group (Usr) endpoint. ADMIN callers receive a paginated list with optional filters. Non-admin callers always receive their own group only, regardless of filters.
 */

@Service
public class HandlerGetGroup {

    private final GroupDao groupDao;
    private final GroupMemberDao groupMemberDao;

    public HandlerGetGroup(GroupDao groupDao, GroupMemberDao groupMemberDao) {
        this.groupDao = groupDao;
        this.groupMemberDao = groupMemberDao;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetGroup> execute(RequestGetGroup request, User caller) {

        if (caller.getRole() != EnumUserRole.ADMIN) {
            GroupMember membership = groupMemberDao.findByUserId(caller.getId())
                .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00020));

            Group group = membership.getGroup();
            List<GroupMember> members = groupMemberDao.findAllByGroupId(group.getId());
            ResponseGetGroup dto = new ResponseGetGroup(group, members);

            return new PageImpl<>(List.of(dto), request.getPagination().toPageable(Sort.by("id").ascending()), 1L);
        }

        Specification<Group> spec = (root, query, cb) -> cb.conjunction();
        spec = SpecBuilder.applyAny(spec, request.getId(), GroupDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getName(), GroupDao::selectWhereName);
        spec = SpecBuilder.applyAny(spec, request.getStatus(), GroupDao::selectWhereStatus);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, GroupDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, GroupDao.UPDATED_DATE_AXIS);

        return SpecBuilder.findAll(groupDao, spec, request.getPagination(), Sort.by("id").ascending())
            .map(g -> new ResponseGetGroup(g, groupMemberDao.findAllByGroupId(g.getId())));
    }
}
