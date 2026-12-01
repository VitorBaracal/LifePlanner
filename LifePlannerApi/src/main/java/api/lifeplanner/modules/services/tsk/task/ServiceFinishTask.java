package api.lifeplanner.modules.services.tsk.task;

import api.lifeplanner.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.dao.modules.tsk.TaskDependencyDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.task.finish.structures.RequestFinishTask;
import api.lifeplanner.modules.endpoints.tsk.task.finish.structures.ResponseFinishTask;
import api.lifeplanner.modules.services.tsk.taskActivity.support.TaskActivityLogService;
import api.lifeplanner.modules.services.tsk.taskRecurrence.support.TaskRecurrenceService;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskActivityAction;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.utils.modules.FieldDiff;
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
    private final TaskActivityLogService taskActivityLogService;

    public ServiceFinishTask(
        TaskDao taskDao,
        TaskDependencyDao taskDependencyDao,
        EffectiveUserService effectiveUserService,
        TaskRecurrenceService taskRecurrenceService,
        TaskActivityLogService taskActivityLogService
    ) {
        this.taskDao = taskDao;
        this.taskDependencyDao = taskDependencyDao;
        this.effectiveUserService = effectiveUserService;
        this.taskRecurrenceService = taskRecurrenceService;
        this.taskActivityLogService = taskActivityLogService;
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

        EnumTaskStatus statusBefore = task.getStatus();
        LocalDateTime completedAtBefore = task.getCompletedAt();
        LocalDateTime completedAt = LocalDateTime.now();

        task.setStatus(EnumTaskStatus.FINISHED);
        task.setCompletedAt(completedAt);
        taskDao.save(task);

        taskActivityLogService.record(
            task.getId(),
            caller,
            EnumTaskActivityAction.FINISHED,
            EnumEntity.TASK,
            task.getId(),
            FieldDiff
                .of("status", statusBefore, EnumTaskStatus.FINISHED)
                .and("completedAt", completedAtBefore, completedAt)
        );

        taskRecurrenceService.onTaskFinished(task);

        return new ResponseFinishTask(task);
    }
}
