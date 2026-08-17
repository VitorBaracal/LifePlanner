package api.lifeplanner.services.filters.tsk;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistDao;
import api.lifeplanner.models.entities.modules.tsk.TaskChecklist;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskChecklist.get.structures.RequestGetTaskChecklist;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklist
 * Description: Builds JPA {@link Specification} filters for GET TaskChecklist from {@link RequestGetTaskChecklist}, including caller scope.
 */

@Component
public class FiltersTaskChecklist {

    private final EffectiveUserService effectiveUserService;

    public FiltersTaskChecklist(EffectiveUserService effectiveUserService) {
        this.effectiveUserService = effectiveUserService;
    }

    public Specification<TaskChecklist> build(RequestGetTaskChecklist request, User caller) {

        Specification<TaskChecklist> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(
            spec,
            effectiveUserService.resolveListFilterUserIds(caller, request.getUser()),
            TaskChecklistDao::selectWhereUserId
        );

        spec = SpecBuilder.applyAny(spec, request.getId(), TaskChecklistDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getTask(), TaskChecklistDao::selectWhereTaskId);
        spec = SpecBuilder.applyAny(spec, request.getName(), TaskChecklistDao::selectWhereName);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, TaskChecklistDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, TaskChecklistDao.UPDATED_DATE_AXIS);

        return spec;
    }
}
