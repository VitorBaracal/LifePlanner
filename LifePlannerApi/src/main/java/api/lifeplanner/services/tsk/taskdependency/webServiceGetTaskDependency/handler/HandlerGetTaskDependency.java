package api.lifeplanner.services.tsk.taskdependency.webServiceGetTaskDependency.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskDependencyDao;
import api.lifeplanner.models.entities.modules.tsk.TaskDependency;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskDependencyType;
import api.lifeplanner.services.tsk.taskdependency.webServiceGetTaskDependency.structures.RequestGetTaskDependency;
import api.lifeplanner.services.tsk.taskdependency.webServiceGetTaskDependency.structures.ResponseGetTaskDependency;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: Event handler for GET TaskDependency (Tsk) endpoint.
 */

@Service
public class HandlerGetTaskDependency {

    private final TaskDependencyDao taskDependencyDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerGetTaskDependency(
        TaskDependencyDao taskDependencyDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskDependencyDao = taskDependencyDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetTaskDependency> execute(RequestGetTaskDependency request, User caller) {

        Specification<TaskDependency> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(
            spec,
            effectiveUserService.resolveListFilterUserIds(caller, request.getUserId()),
            TaskDependencyDao::selectWhereUserId
        );

        spec = SpecBuilder.applyAny(spec, request.getId(), TaskDependencyDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getOriginTaskId(), TaskDependencyDao::selectWhereOriginTaskId);
        spec = SpecBuilder.applyAny(spec, request.getTargetTaskId(), TaskDependencyDao::selectWhereTargetTaskId);
        spec = SpecBuilder.applyAny(
            spec,
            request.getType(),
            type -> TaskDependencyDao.selectWhereType(EnumTaskDependencyType.valueOf(type.toUpperCase()))
        );
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, TaskDependencyDao.CREATED_DATE_AXIS);

        return SpecBuilder.findAll(taskDependencyDao, spec, request.getPagination(), Sort.by("id").ascending())
            .map(ResponseGetTaskDependency::new);
    }
}
