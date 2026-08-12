package api.lifeplanner.services.filters.tsk;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskRecurrenceDao;
import api.lifeplanner.models.entities.modules.tsk.TaskRecurrence;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskRecurrence.get.structures.RequestGetTaskRecurrence;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskRecurrenceInterval;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: Builds JPA {@link Specification} filters for GET TaskRecurrence from {@link RequestGetTaskRecurrence}, including caller scope.
 */

@Component
public class FiltersTaskRecurrence {

    private final EffectiveUserService effectiveUserService;

    public FiltersTaskRecurrence(EffectiveUserService effectiveUserService) {
        this.effectiveUserService = effectiveUserService;
    }

    public Specification<TaskRecurrence> build(RequestGetTaskRecurrence request, User caller) {

        Specification<TaskRecurrence> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(
            spec,
            effectiveUserService.resolveListFilterUserIds(caller, request.getUser()),
            TaskRecurrenceDao::selectWhereUserId
        );

        spec = SpecBuilder.applyAny(spec, request.getId(), TaskRecurrenceDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getMotherTask(), TaskRecurrenceDao::selectWhereMotherTaskId);
        spec = SpecBuilder.applyAny(spec, request.getActive(), TaskRecurrenceDao::selectWhereActive);
        spec = SpecBuilder.applyAny(
            spec,
            request.getIntervalUnit(),
            unit -> TaskRecurrenceDao.selectWhereIntervalUnit(EnumTaskRecurrenceInterval.valueOf(unit.toUpperCase()))
        );
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, TaskRecurrenceDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, TaskRecurrenceDao.UPDATED_DATE_AXIS);

        return spec;
    }
}
