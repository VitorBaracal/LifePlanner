package api.lifeplanner.services.business.tsk.task;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.dao.modules.tsk.TaskDependencyDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.task.finish.structures.RequestFinishTask;
import api.lifeplanner.services.core.tsk.task.finish.structures.ResponseFinishTask;
import api.lifeplanner.services.business.tsk.taskRecurrence.support.TaskRecurrenceService;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.utils.modules.TaskDependencyUtils;
import api.lifeplanner.shared.utils.modules.TaskUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Business service that finishes a task, enforces dependency resolution, and advances recurrence.
 */

@Service
public class ServiceFinishTask {

    private final TaskDao taskDao;
    private final TaskDependencyDao taskDependencyDao;
    private final EffectiveUserService effectiveUserService;
    private final TaskRecurrenceService taskRecurrenceService;

    public ServiceFinishTask(
        TaskDao taskDao,
        TaskDependencyDao taskDependencyDao,
        EffectiveUserService effectiveUserService,
        TaskRecurrenceService taskRecurrenceService
    ) {
        this.taskDao = taskDao;
        this.taskDependencyDao = taskDependencyDao;
        this.effectiveUserService = effectiveUserService;
        this.taskRecurrenceService = taskRecurrenceService;
    }

    @Transactional
    public ResponseFinishTask execute(RequestFinishTask request, User caller) {

        Task task = taskDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));

        effectiveUserService.assertTaskAccess(caller, task);
        TaskUtils.assertSprintAcceptsTaskChanges(task.getSprint());

        if (task.getStatus() == EnumTaskStatus.FINISHED) {
            throw new OperationException(EnumMessageOperation.OEX00055);
        }

        TaskDependencyUtils.assertCanFinish(taskDao, taskDependencyDao, task.getId());

        task.setStatus(EnumTaskStatus.FINISHED);
        task.setCompletedAt(LocalDateTime.now());
        taskDao.save(task);

        taskRecurrenceService.onTaskFinished(task);

        return new ResponseFinishTask(task);
    }
}
