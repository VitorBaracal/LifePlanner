package api.lifeplanner.services.filters.tsk;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.task.get.structures.RequestGetTask;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskPriority;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskStatus;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Builds JPA {@link Specification} filters for GET Task from {@link RequestGetTask}, including caller scope.
 */

@Component
public class FiltersTask {

    private final EffectiveUserService effectiveUserService;

    public FiltersTask(EffectiveUserService effectiveUserService) {
        this.effectiveUserService = effectiveUserService;
    }

    public Specification<Task> build(RequestGetTask request, User caller) {

        Specification<Task> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(
            spec,
            effectiveUserService.resolveListFilterUserIds(caller, request.getUser()),
            TaskDao::selectWhereUserId
        );

        spec = SpecBuilder.applyAny(spec, request.getId(), TaskDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getGroup(), TaskDao::selectWhereGroupId);
        spec = SpecBuilder.applyAny(spec, request.getSprint(), TaskDao::selectWhereSprintId);
        spec = SpecBuilder.applyAny(spec, request.getTitle(), TaskDao::selectWhereTitle);
        spec = SpecBuilder.applyAny(spec, request.getStatus(), s -> TaskDao.selectWhereStatus(EnumTaskStatus.valueOf(s.toUpperCase())));
        spec = SpecBuilder.applyAny(spec, request.getPriority(), p -> TaskDao.selectWherePriority(EnumTaskPriority.valueOf(p.toUpperCase())));
        spec = SpecBuilder.applyIf(spec, request.getStartDate(), TaskDao::selectWhereStartDate);
        spec = SpecBuilder.applyIf(spec, request.getDueDate(), TaskDao::selectWhereDueDate);
        spec = SpecBuilder.applyIf(spec, request.getCompletedAt(), TaskDao::selectWhereCompletedAt);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, TaskDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, TaskDao.UPDATED_DATE_AXIS);

        return spec;
    }
}
