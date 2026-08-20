package api.lifeplanner.modules.filters.usr;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.usr.GroupDao;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.modules.endpoints.usr.userGroup.get.structures.RequestGetGroup;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Builds JPA {@link Specification} filters for GET Group (admin list) from {@link RequestGetGroup}.
 */

@Component
public class FiltersGroup {

    public Specification<Group> build(RequestGetGroup request) {

        Specification<Group> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(spec, request.getId(), GroupDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getName(), GroupDao::selectWhereName);
        spec = SpecBuilder.applyAny(spec, request.getStatus(), GroupDao::selectWhereStatus);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, GroupDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, GroupDao.UPDATED_DATE_AXIS);

        return spec;
    }
}
