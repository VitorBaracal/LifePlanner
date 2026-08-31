package api.lifeplanner.modules.endpoints.usr.userFunction.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.usr.UserFunctionDao;
import api.lifeplanner.modules.endpoints.usr.userFunction.get.structures.RequestGetUserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.get.structures.ResponseGetUserFunction;
import api.lifeplanner.modules.filters.usr.FiltersUserFunction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Description: Event handler for GET UserFunction (Usr) endpoint. Uses {@link FiltersUserFunction} for filter specs.
 */

@Service
public class HandlerGetUserFunction {

    private final UserFunctionDao userFunctionDao;
    private final FiltersUserFunction filtersUserFunction;

    public HandlerGetUserFunction(UserFunctionDao userFunctionDao, FiltersUserFunction filtersUserFunction) {
        this.userFunctionDao = userFunctionDao;
        this.filtersUserFunction = filtersUserFunction;
    }

    public Page<ResponseGetUserFunction> execute(RequestGetUserFunction request) {
        return SpecBuilder.findAll(
            userFunctionDao,
            filtersUserFunction.build(request),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(ResponseGetUserFunction::new);
    }
}
