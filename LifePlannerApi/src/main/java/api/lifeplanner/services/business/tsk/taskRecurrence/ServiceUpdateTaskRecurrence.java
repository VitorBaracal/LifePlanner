package api.lifeplanner.services.business.tsk.taskRecurrence;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskRecurrenceDao;
import api.lifeplanner.models.entities.modules.tsk.TaskRecurrence;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.tsk.taskRecurrence.support.TaskRecurrenceService;
import api.lifeplanner.services.core.tsk.taskRecurrence.put.structures.RequestPutTaskRecurrence;
import api.lifeplanner.services.core.tsk.taskRecurrence.put.structures.ResponsePutTaskRecurrence;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskRecurrenceInterval;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: Business service that updates a recurrence series and refreshes its horizon.
 */

@Service
public class ServiceUpdateTaskRecurrence {

    private final TaskRecurrenceDao taskRecurrenceDao;
    private final EffectiveUserService effectiveUserService;
    private final TaskRecurrenceService taskRecurrenceService;

    public ServiceUpdateTaskRecurrence(
        TaskRecurrenceDao taskRecurrenceDao,
        EffectiveUserService effectiveUserService,
        TaskRecurrenceService taskRecurrenceService
    ) {
        this.taskRecurrenceDao = taskRecurrenceDao;
        this.effectiveUserService = effectiveUserService;
        this.taskRecurrenceService = taskRecurrenceService;
    }

    @Transactional
    public ResponsePutTaskRecurrence execute(RequestPutTaskRecurrence request, User caller) {

        TaskRecurrence recurrence = taskRecurrenceDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00050));

        effectiveUserService.assertTaskAccess(caller, recurrence.getMotherTask());

        if (request.getIntervalUnit() != null) {
            recurrence.setIntervalUnit(EnumTaskRecurrenceInterval.valueOf(request.getIntervalUnit().toUpperCase()));
        }

        if (request.getIntervalValue() != null) {
            TaskRecurrenceService.assertIntervalValue(request.getIntervalValue());
            recurrence.setIntervalValue(request.getIntervalValue());
        }

        if (request.getEndsAt() != null) {
            if (request.getEndsAt().isBlank()) {
                recurrence.setEndsAt(null);
            } else {
                recurrence.setEndsAt(LocalDateTime.parse(request.getEndsAt(), DateTimeFormatter.ISO_DATE_TIME));
            }
        }

        if (request.getIncludeChildren() != null) {
            recurrence.setIncludeChildren(request.getIncludeChildren());
        }

        if (request.getHorizon() != null) {
            TaskRecurrenceService.assertHorizon(request.getHorizon());
            recurrence.setHorizon(request.getHorizon());
        }

        if (request.getActive() != null) {
            recurrence.setActive(request.getActive());
        }

        taskRecurrenceDao.save(recurrence);
        taskRecurrenceService.ensureHorizon(recurrence);

        return new ResponsePutTaskRecurrence(recurrence);
    }
}
