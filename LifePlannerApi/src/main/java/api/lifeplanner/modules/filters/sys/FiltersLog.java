package api.lifeplanner.modules.filters.sys;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.sys.LogDao;
import api.lifeplanner.models.entities.modules.sys.Log;
import api.lifeplanner.modules.endpoints.sys.log.get.structures.RequestGetLog;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Log
 * Description: Builds JPA {@link Specification} filters for GET Log from {@link RequestGetLog}.
 */

@Component
public class FiltersLog {

    public Specification<Log> build(RequestGetLog request) {

        Specification<Log> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(spec, request.getId(), LogDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getEndpoint(), LogDao::selectWhereEndpoint);
        spec = SpecBuilder.applyAny(spec, request.getMethod(), LogDao::selectWhereHttpMethod);
        spec = SpecBuilder.applyAny(spec, request.getStatusCode(), LogDao::selectWhereStatusCode);
        spec = SpecBuilder.applyAny(spec, request.getStatus(), LogDao::selectWhereStatus);
        spec = SpecBuilder.applyAny(spec, request.getDuration(), LogDao::selectWhereDurationMs);
        spec = SpecBuilder.applyAny(spec, request.getRelated(), LogDao::selectWhereRelatedId);
        spec = SpecBuilder.applyAny(spec, request.getUser(), LogDao::selectWhereUserId);
        spec = SpecBuilder.applyAny(spec, request.getIp(), LogDao::selectWhereIpAddress);
        spec = SpecBuilder.applyAny(spec, request.getErrorCode(), LogDao::selectWhereErrorCode);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, LogDao.CREATED_DATE_AXIS);

        return spec;
    }
}
