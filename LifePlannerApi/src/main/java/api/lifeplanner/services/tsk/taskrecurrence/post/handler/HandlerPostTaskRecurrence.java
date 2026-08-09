package api.lifeplanner.services.tsk.taskrecurrence.post.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.tsk.TaskRecurrence;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskRecurrenceInterval;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.tsk.taskrecurrence.post.structures.RequestPostTaskRecurrence;
import api.lifeplanner.services.tsk.taskrecurrence.post.structures.ResponsePostTaskRecurrence;
import api.lifeplanner.services.tsk.taskrecurrence.support.TaskRecurrenceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: Event handler for POST TaskRecurrence (Tsk) endpoint.
 */

@Service
public class HandlerPostTaskRecurrence {

    private final TaskDao taskDao;
    private final EffectiveUserService effectiveUserService;
    private final TaskRecurrenceService taskRecurrenceService;

    public HandlerPostTaskRecurrence(
        TaskDao taskDao,
        EffectiveUserService effectiveUserService,
        TaskRecurrenceService taskRecurrenceService
    ) {
        this.taskDao = taskDao;
        this.effectiveUserService = effectiveUserService;
        this.taskRecurrenceService = taskRecurrenceService;
    }

    @Transactional
    public ResponsePostTaskRecurrence execute(RequestPostTaskRecurrence request, User caller) {

        Task mother = taskDao.findById(request.getTask())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));

        effectiveUserService.assertTaskAccess(caller, mother);

        EnumTaskRecurrenceInterval intervalUnit =
            EnumTaskRecurrenceInterval.valueOf(request.getIntervalUnit().toUpperCase());

        LocalDateTime endsAt = null;
        if (request.getEndsAt() != null && !request.getEndsAt().isBlank()) {
            endsAt = LocalDateTime.parse(request.getEndsAt(), DateTimeFormatter.ISO_DATE_TIME);
        }

        boolean includeChildren = Boolean.TRUE.equals(request.getIncludeChildren());

        TaskRecurrence recurrence = taskRecurrenceService.createSeries(
            mother,
            intervalUnit,
            request.getIntervalValue(),
            endsAt,
            includeChildren,
            request.getHorizon(),
            caller
        );

        return new ResponsePostTaskRecurrence(recurrence);
    }
}