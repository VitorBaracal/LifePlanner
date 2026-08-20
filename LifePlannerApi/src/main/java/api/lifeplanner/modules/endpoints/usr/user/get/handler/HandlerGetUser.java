package api.lifeplanner.modules.endpoints.usr.user.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.modules.endpoints.usr.user.get.structures.RequestGetUser;
import api.lifeplanner.modules.endpoints.usr.user.get.structures.ResponseGetUser;
import api.lifeplanner.modules.filters.usr.FiltersUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

/**
 * Created at: 06/03/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: User
 * Description: Event handler for GET User (Usr) endpoint. Uses {@link FiltersUser} for filter specs and {@link UserDao} for pagination.
 */

@Service
public class HandlerGetUser {

    private final UserDao userDao;
    private final FiltersUser filtersUser;

    public HandlerGetUser(UserDao userDao, FiltersUser filtersUser) {
        this.userDao = userDao;
        this.filtersUser = filtersUser;
    }

    public Page<ResponseGetUser> execute(RequestGetUser request) {
        return SpecBuilder.findAll(
            userDao,
            filtersUser.build(request),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(ResponseGetUser::new);
    }
}
