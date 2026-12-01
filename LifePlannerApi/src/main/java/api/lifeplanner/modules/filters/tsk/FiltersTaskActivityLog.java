package api.lifeplanner.modules.filters.tsk;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskActivityLogDao;
import api.lifeplanner.models.entities.modules.tsk.TaskActivityLog;
import api.lifeplanner.modules.endpoints.tsk.taskActivityLog.get.structures.RequestGetTaskActivityLog;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 22/11/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskActivityLog
 * Description: Builds JPA {@link Specification} filters for GET TaskActivityLog.
 */

@Component
public class FiltersTaskActivityLog {

    public Specification<TaskActivityLog> build(RequestGetTaskActivityLog request) {

        Specification<TaskActivityLog> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(spec, request.getId(), TaskActivityLogDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getTask(), TaskActivityLogDao::selectWhereTaskId);
        spec = SpecBuilder.applyAny(spec, request.getUser(), TaskActivityLogDao::selectWhereUserId);
        spec = SpecBuilder.applyAny(spec, request.getAction(), TaskActivityLogDao::selectWhereAction);
        spec = SpecBuilder.applyAny(spec, request.getEntity(), TaskActivityLogDao::selectWhereEntity);
        spec = SpecBuilder.applyAny(spec, request.getObjectId(), TaskActivityLogDao::selectWhereObjectId);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, TaskActivityLogDao.CREATED_DATE_AXIS);

        return spec;
    }
}
