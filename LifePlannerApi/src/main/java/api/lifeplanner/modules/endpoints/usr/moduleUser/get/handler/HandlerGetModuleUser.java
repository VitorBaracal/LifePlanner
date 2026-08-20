package api.lifeplanner.modules.endpoints.usr.moduleUser.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.usr.ModuleUserDao;
import api.lifeplanner.modules.endpoints.usr.moduleUser.get.structures.RequestGetModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.get.structures.ResponseGetModuleUser;
import api.lifeplanner.modules.filters.usr.FiltersModuleUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

/**
 * Created at: 19/04/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: Event handler for GET ModuleUser (Usr) endpoint. Uses {@link FiltersModuleUser} for filter specs.
 */

@Service
public class HandlerGetModuleUser {

    private final ModuleUserDao moduleUserDao;
    private final FiltersModuleUser filtersModuleUser;

    public HandlerGetModuleUser(ModuleUserDao moduleUserDao, FiltersModuleUser filtersModuleUser) {
        this.moduleUserDao = moduleUserDao;
        this.filtersModuleUser = filtersModuleUser;
    }

    public Page<ResponseGetModuleUser> execute(RequestGetModuleUser request) {
        return SpecBuilder.findAll(
            moduleUserDao,
            filtersModuleUser.build(request),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(ResponseGetModuleUser::new);
    }
}
