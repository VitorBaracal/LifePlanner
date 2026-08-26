package api.lifeplanner.modules.filters.sys;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.sys.FunctionDao;
import api.lifeplanner.models.entities.modules.sys.Function;
import api.lifeplanner.modules.endpoints.sys.function.get.structures.RequestGetFunction;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Function
 * Description: Builds JPA {@link Specification} filters for GET Function from {@link RequestGetFunction}.
 */

@Component
public class FiltersFunction {

    public Specification<Function> build(RequestGetFunction request) {

        Specification<Function> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(spec, request.getId(), FunctionDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getCode(), FunctionDao::selectWhereCode);
        spec = SpecBuilder.applyAny(spec, request.getName(), FunctionDao::selectWhereName);
        spec = SpecBuilder.applyAny(spec, request.getMethod(), FunctionDao::selectWhereHttpMethod);
        spec = SpecBuilder.applyAny(spec, request.getEntity(), FunctionDao::selectWhereEntity);
        spec = SpecBuilder.applyAny(spec, request.getModule(), FunctionDao::selectWhereModule);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, FunctionDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, FunctionDao.UPDATED_DATE_AXIS);

        return spec;
    }
}
