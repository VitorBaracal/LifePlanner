package api.lifeplanner.modules.services.tsk.task;

import api.lifeplanner.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.task.put.structures.RequestPutTask;
import api.lifeplanner.modules.endpoints.tsk.task.put.structures.ResponsePutTask;
import api.lifeplanner.modules.services.tsk.taskActivity.support.TaskActivityLogService;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskActivityAction;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskPriority;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.utils.modules.FieldDiff;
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
    private final TaskActivityLogService taskActivityLogService;

    public ServiceUpdateTask(
        TaskDao taskDao,
        EffectiveUserService effectiveUserService,
        TaskActivityLogService taskActivityLogService
    ) {
        this.taskDao = taskDao;
        this.effectiveUserService = effectiveUserService;
        this.taskActivityLogService = taskActivityLogService;
    }

    @Transactional
    public ResponsePutTask execute(RequestPutTask request, User caller) {

        Task task = taskDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));

        effectiveUserService.assertTaskAccess(caller, task);

        TaskUtils.assertSprintAcceptsTaskChanges(task.getSprint());

        String titleBefore = task.getTitle();
        String descriptionBefore = task.getDescription();
        EnumTaskStatus statusBefore = task.getStatus();
        EnumTaskPriority priorityBefore = task.getPriority();
        var startDateBefore = task.getStartDate();
        var dueDateBefore = task.getDueDate();
        var completedAtBefore = task.getCompletedAt();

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

        FieldDiff diff = FieldDiff
            .of("title", titleBefore, task.getTitle())
            .and("description", descriptionBefore, task.getDescription())
            .and("status", statusBefore, task.getStatus())
            .and("priority", priorityBefore, task.getPriority())
            .and("startDate", startDateBefore, task.getStartDate())
            .and("dueDate", dueDateBefore, task.getDueDate())
            .and("completedAt", completedAtBefore, task.getCompletedAt());

        taskDao.save(task);

        if (!diff.isEmpty()) {
            EnumTaskActivityAction action = resolveUpdateAction(diff);
            taskActivityLogService.record(
                task.getId(),
                caller,
                action,
                EnumEntity.TASK,
                task.getId(),
                diff
            );
        }

        return new ResponsePutTask(task);
    }

    private static EnumTaskActivityAction resolveUpdateAction(FieldDiff diff) {
        var changes = diff.build();
        if (changes.size() == 1 && "status".equals(changes.get(0).getField())) {
            return EnumTaskActivityAction.STATUS_CHANGED;
        }
        if (changes.size() == 1 && "priority".equals(changes.get(0).getField())) {
            return EnumTaskActivityAction.PRIORITY_CHANGED;
        }
        return EnumTaskActivityAction.UPDATED;
    }
}
