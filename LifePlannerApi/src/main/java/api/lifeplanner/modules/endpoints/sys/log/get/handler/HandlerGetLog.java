package api.lifeplanner.modules.endpoints.sys.log.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.sys.LogDao;
import api.lifeplanner.modules.endpoints.sys.log.get.structures.RequestGetLog;
import api.lifeplanner.modules.endpoints.sys.log.get.structures.ResponseGetLog;
import api.lifeplanner.modules.filters.sys.FiltersLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

/**
 * Created at: 04/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Log
 * Description: Event handler for GET Log (Sys) endpoint. Uses {@link FiltersLog} for filter specs and {@link LogDao} for pagination.
 */

@Service
public class HandlerGetLog {

    private final LogDao logDao;
    private final FiltersLog filtersLog;

    public HandlerGetLog(LogDao logDao, FiltersLog filtersLog) {
        this.logDao = logDao;
        this.filtersLog = filtersLog;
    }

    public Page<ResponseGetLog> execute(RequestGetLog request) {
        return SpecBuilder.findAll(
            logDao,
            filtersLog.build(request),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(ResponseGetLog::new);
    }
}
