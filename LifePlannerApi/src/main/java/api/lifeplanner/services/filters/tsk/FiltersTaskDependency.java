package api.lifeplanner.services.filters.tsk;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskDependencyDao;
import api.lifeplanner.models.entities.modules.tsk.TaskDependency;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskdependency.get.structures.RequestGetTaskDependency;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskDependencyType;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: Builds JPA {@link Specification} filters for GET TaskDependency from {@link RequestGetTaskDependency}, including caller scope.
 */

@Component
public class FiltersTaskDependency {

    private final EffectiveUserService effectiveUserService;

    public FiltersTaskDependency(EffectiveUserService effectiveUserService) {
        this.effectiveUserService = effectiveUserService;
    }

    public Specification<TaskDependency> build(RequestGetTaskDependency request, User caller) {

        Specification<TaskDependency> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(
            spec,
            effectiveUserService.resolveListFilterUserIds(caller, request.getUser()),
            TaskDependencyDao::selectWhereUserId
        );

        spec = SpecBuilder.applyAny(spec, request.getId(), TaskDependencyDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getOriginTask(), TaskDependencyDao::selectWhereOriginTaskId);
        spec = SpecBuilder.applyAny(spec, request.getTargetTask(), TaskDependencyDao::selectWhereTargetTaskId);
        spec = SpecBuilder.applyAny(
            spec,
            request.getType(),
            type -> TaskDependencyDao.selectWhereType(EnumTaskDependencyType.valueOf(type.toUpperCase()))
        );
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, TaskDependencyDao.CREATED_DATE_AXIS);

        return spec;
    }
}
