package api.lifeplanner.modules.endpoints.usr.userGroup.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.usr.GroupDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.usr.userGroup.get.structures.RequestGetGroup;
import api.lifeplanner.modules.endpoints.usr.userGroup.get.structures.ResponseGetGroup;
import api.lifeplanner.modules.filters.usr.FiltersGroup;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.usr.EnumUserRole;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Event handler for GET Group (Usr) endpoint. Uses {@link FiltersGroup} for admin list filters; non-admin callers receive their own group with members.
 */

@Service
public class HandlerGetGroup {

    private final GroupDao groupDao;
    private final GroupMemberDao groupMemberDao;
    private final FiltersGroup filtersGroup;

    public HandlerGetGroup(GroupDao groupDao, GroupMemberDao groupMemberDao, FiltersGroup filtersGroup) {
        this.groupDao = groupDao;
        this.groupMemberDao = groupMemberDao;
        this.filtersGroup = filtersGroup;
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

        return SpecBuilder.findAll(
            groupDao,
            filtersGroup.build(request),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(g -> new ResponseGetGroup(g, groupMemberDao.findAllByGroupId(g.getId())));
    }
}
