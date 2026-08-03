package api.lifeplanner.services.sys.log.webServiceGetLog.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.sys.LogDao;
import api.lifeplanner.models.entities.modules.sys.Log;
import api.lifeplanner.services.sys.log.webServiceGetLog.structures.RequestGetLog;
import api.lifeplanner.services.sys.log.webServiceGetLog.structures.ResponseGetLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

/**
 * Created at: 04/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Log
 * Description: Event handler for GET Log (Sys) endpoint. Uses {@link LogDao} with {@link SpecBuilder} and specifications for optional filters; applies created_* date axis only ({@code sys_logs} has no {@code updated_at}).
 */

@Service
public class HandlerGetLog {

    private final LogDao logDao;

    public HandlerGetLog(LogDao logDao) {
        this.logDao = logDao;
    }

    public Page<ResponseGetLog> execute(RequestGetLog request) {

        Specification<Log> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(spec, request.getId(), LogDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getEndpoint(), LogDao::selectWhereEndpoint);
        spec = SpecBuilder.applyAny(spec, request.getMethod(), LogDao::selectWhereHttpMethod);
        spec = SpecBuilder.applyAny(spec, request.getStatusCode(), LogDao::selectWhereStatusCode);
        spec = SpecBuilder.applyAny(spec, request.getStatus(), LogDao::selectWhereStatus);
        spec = SpecBuilder.applyAny(spec, request.getDuration(), LogDao::selectWhereDurationMs);
        spec = SpecBuilder.applyAny(spec, request.getRelatedId(), LogDao::selectWhereRelatedId);
        spec = SpecBuilder.applyAny(spec, request.getUserId(), LogDao::selectWhereUserId);
        spec = SpecBuilder.applyAny(spec, request.getIp(), LogDao::selectWhereIpAddress);
        spec = SpecBuilder.applyAny(spec, request.getErrorCode(), LogDao::selectWhereErrorCode);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, LogDao.CREATED_DATE_AXIS);

        return SpecBuilder.findAll(logDao, spec, request.getPagination(), Sort.by("id").ascending())
            .map(ResponseGetLog::new);
    }
}
