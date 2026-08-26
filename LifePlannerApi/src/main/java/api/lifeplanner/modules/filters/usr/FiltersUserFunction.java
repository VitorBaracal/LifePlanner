package api.lifeplanner.modules.filters.usr;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.usr.UserFunctionDao;
import api.lifeplanner.models.entities.modules.usr.UserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.get.structures.RequestGetUserFunction;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Description: Builds JPA {@link Specification} filters for GET UserFunction from {@link RequestGetUserFunction}.
 */

@Component
public class FiltersUserFunction {

    public Specification<UserFunction> build(RequestGetUserFunction request) {

        Specification<UserFunction> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(spec, request.getId(), UserFunctionDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getUser(), UserFunctionDao::selectWhereUserId);
        spec = SpecBuilder.applyAny(spec, request.getFunction(), UserFunctionDao::selectWhereFunctionId);
        spec = SpecBuilder.applyAny(spec, request.getCode(), UserFunctionDao::selectWhereFunctionCode);
        spec = SpecBuilder.applyAny(spec, request.getName(), UserFunctionDao::selectWhereFunctionName);
        spec = SpecBuilder.applyAny(spec, request.getMethod(), UserFunctionDao::selectWhereFunctionHttpMethod);
        spec = SpecBuilder.applyAny(spec, request.getEntity(), UserFunctionDao::selectWhereFunctionEntity);
        spec = SpecBuilder.applyAny(spec, request.getModule(), UserFunctionDao::selectWhereFunctionModule);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, UserFunctionDao.CREATED_DATE_AXIS);

        return spec;
    }
}
