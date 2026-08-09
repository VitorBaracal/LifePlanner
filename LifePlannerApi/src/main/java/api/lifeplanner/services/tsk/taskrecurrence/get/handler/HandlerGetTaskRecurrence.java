package api.lifeplanner.services.tsk.taskrecurrence.get.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskRecurrenceDao;
import api.lifeplanner.models.entities.modules.tsk.TaskRecurrence;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskRecurrenceInterval;
import api.lifeplanner.services.tsk.taskrecurrence.get.structures.RequestGetTaskRecurrence;
import api.lifeplanner.services.tsk.taskrecurrence.get.structures.ResponseGetTaskRecurrence;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: Event handler for GET TaskRecurrence (Tsk) endpoint.
 */

@Service
public class HandlerGetTaskRecurrence {

    private final TaskRecurrenceDao taskRecurrenceDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerGetTaskRecurrence(
        TaskRecurrenceDao taskRecurrenceDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskRecurrenceDao = taskRecurrenceDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetTaskRecurrence> execute(RequestGetTaskRecurrence request, User caller) {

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

        return SpecBuilder.findAll(taskRecurrenceDao, spec, request.getPagination(), Sort.by("id").ascending())
            .map(ResponseGetTaskRecurrence::new);
    }
}