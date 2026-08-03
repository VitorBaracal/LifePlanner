package api.lifeplanner.services.usr.moduleuser.webServiceGetModuleUser.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.usr.ModuleUserDao;
import api.lifeplanner.models.entities.modules.usr.ModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServiceGetModuleUser.structures.RequestGetModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServiceGetModuleUser.structures.ResponseGetModuleUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

/**
 * Created at: 19/04/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: Event handler for GET ModuleUser (Usr) endpoint. Uses {@link ModuleUserDao} with {@link SpecBuilder} and specifications for optional filters.
 */

@Service
public class HandlerGetModuleUser {

    private final ModuleUserDao moduleUserDao;

    public HandlerGetModuleUser(ModuleUserDao moduleUserDao) {
        this.moduleUserDao = moduleUserDao;
    }

    public Page<ResponseGetModuleUser> execute(RequestGetModuleUser request) {

        Specification<ModuleUser> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(spec, request.getId(), ModuleUserDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getUserId(), ModuleUserDao::selectWhereUserId);
        spec = SpecBuilder.applyAny(spec, request.getModuleId(), ModuleUserDao::selectWhereModuleId);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, ModuleUserDao.CREATED_DATE_AXIS);

        return SpecBuilder.findAll(moduleUserDao, spec, request.getPagination(), Sort.by("id").ascending())
            .map(ResponseGetModuleUser::new);
    }
}
