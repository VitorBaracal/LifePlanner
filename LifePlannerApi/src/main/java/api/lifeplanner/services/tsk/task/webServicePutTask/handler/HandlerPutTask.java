package api.lifeplanner.services.tsk.task.webServicePutTask.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.modules.TaskUtils;
import api.lifeplanner.models.utils.shared.SystemUtils;
import api.lifeplanner.services.tsk.task.webServicePutTask.structures.RequestPutTask;
import api.lifeplanner.services.tsk.task.webServicePutTask.structures.ResponsePutTask;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Created at: 13/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Event handler for PUT Task (Tsk) endpoint. Updates mutable fields; sprint, user, and group are immutable. Rejects updates in finished sprints. Title unique per sprint.
 */

@Service
public class HandlerPutTask {

    private final TaskDao taskDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerPutTask(TaskDao taskDao, EffectiveUserService effectiveUserService) {
        this.taskDao = taskDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponsePutTask execute(RequestPutTask request, User caller) {

        Task task = taskDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));

        effectiveUserService.assertTaskAccess(caller, task);

        TaskUtils.assertSprintAcceptsTaskChanges(task.getSprint());

        EnumTaskStatus statusBefore = task.getStatus();
        Long sprintId = task.getSprint().getId();

        if (request.getTitle() != null) {
            String trimmedTitle = request.getTitle().trim();
            if (taskDao.existsBySprint_IdAndTitleIgnoreCaseAndIdNot(sprintId, trimmedTitle, task.getId())) {
                throw new OperationException(EnumMessageOperation.OEX00032);
            }
            task.setTitle(trimmedTitle);
        }

        if (request.getDescription() != null) {
            task.setDescription(request.getDescription().isBlank() ? null : request.getDescription().trim());
        }

        if (request.getPriority() != null) {
            task.setPriority(EnumTaskPriority.valueOf(request.getPriority().toUpperCase()));
        }

        SystemUtils.ScheduleDateTimes schedule = SystemUtils.requireValidScheduleForUpdate(
            request.getStartDate(),
            request.getDueDate(),
            task.getStartDate(),
            task.getDueDate()
        );

        if (request.getStartDate() != null) {
            task.setStartDate(schedule.startDate());
        }

        if (request.getDueDate() != null) {
            task.setDueDate(schedule.dueDate());
        }

        if (request.getStatus() != null) {
            task.setStatus(EnumTaskStatus.valueOf(request.getStatus().toUpperCase()));
        }

        EnumTaskStatus statusAfter = task.getStatus();

        if (statusAfter == EnumTaskStatus.FINISHED && statusBefore != EnumTaskStatus.FINISHED) {
            task.setCompletedAt(LocalDateTime.now());
        } else if (statusAfter != EnumTaskStatus.FINISHED && statusBefore == EnumTaskStatus.FINISHED) {
            task.setCompletedAt(null);
        }

        taskDao.save(task);
        return new ResponsePutTask(task);
    }
}
