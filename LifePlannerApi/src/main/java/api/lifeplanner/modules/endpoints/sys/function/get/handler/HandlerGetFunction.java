package api.lifeplanner.modules.endpoints.sys.function.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.sys.FunctionDao;
import api.lifeplanner.modules.endpoints.sys.function.get.structures.RequestGetFunction;
import api.lifeplanner.modules.endpoints.sys.function.get.structures.ResponseGetFunction;
import api.lifeplanner.modules.filters.sys.FiltersFunction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Function
 * Description: Event handler for GET Function (Sys) endpoint. Uses {@link FiltersFunction} for filter specs and {@link FunctionDao} for pagination.
 */

@Service
public class HandlerGetFunction {

    private final FunctionDao functionDao;
    private final FiltersFunction filtersFunction;

    public HandlerGetFunction(FunctionDao functionDao, FiltersFunction filtersFunction) {
        this.functionDao = functionDao;
        this.filtersFunction = filtersFunction;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetFunction> execute(RequestGetFunction request) {
        return SpecBuilder.findAll(
            functionDao,
            filtersFunction.build(request),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(ResponseGetFunction::new);
    }
}
