package api.lifeplanner.modules.filters.usr;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.usr.ModuleUserDao;
import api.lifeplanner.models.entities.modules.usr.ModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.get.structures.RequestGetModuleUser;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: Builds JPA {@link Specification} filters for GET ModuleUser from {@link RequestGetModuleUser}.
 */

@Component
public class FiltersModuleUser {

    public Specification<ModuleUser> build(RequestGetModuleUser request) {

        Specification<ModuleUser> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(spec, request.getId(), ModuleUserDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getUser(), ModuleUserDao::selectWhereUserId);
        spec = SpecBuilder.applyAny(spec, request.getModule(), ModuleUserDao::selectWhereModuleId);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, ModuleUserDao.CREATED_DATE_AXIS);

        return spec;
    }
}
