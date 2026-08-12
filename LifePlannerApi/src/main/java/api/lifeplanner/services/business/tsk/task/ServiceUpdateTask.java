package api.lifeplanner.services.business.tsk.task;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.task.put.structures.RequestPutTask;
import api.lifeplanner.services.core.tsk.task.put.structures.ResponsePutTask;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskPriority;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.utils.modules.TaskUtils;
import api.lifeplanner.shared.utils.shared.SystemUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Business service that updates a task; FINISHED status must use finishTask.
 */

@Service
public class ServiceUpdateTask {

    private final TaskDao taskDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceUpdateTask(TaskDao taskDao, EffectiveUserService effectiveUserService) {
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
        Long sprint = task.getSprint().getId();

        if (request.getTitle() != null) {
            String trimmedTitle = request.getTitle().trim();
            if (taskDao.existsBySprint_IdAndTitleIgnoreCaseAndIdNot(sprint, trimmedTitle, task.getId())) {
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
            EnumTaskStatus newStatus = EnumTaskStatus.valueOf(request.getStatus().toUpperCase());
            if (newStatus == EnumTaskStatus.FINISHED) {
                throw new OperationException(EnumMessageOperation.OEX00056);
            }
            task.setStatus(newStatus);
        }

        EnumTaskStatus statusAfter = task.getStatus();

        if (statusAfter != EnumTaskStatus.FINISHED && statusBefore == EnumTaskStatus.FINISHED) {
            task.setCompletedAt(null);
        }

        taskDao.save(task);
        return new ResponsePutTask(task);
    }
}
