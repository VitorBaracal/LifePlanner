package api.lifeplanner.modules.services.tsk.task;

import api.lifeplanner.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.SprintDao;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.tsk.Sprint;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.task.post.structures.RequestPostTask;
import api.lifeplanner.modules.endpoints.tsk.task.post.structures.ResponsePostTask;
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

import java.time.LocalDateTime;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Business service that creates a task with sprint access, schedule, and title uniqueness checks.
 */

@Service
public class ServiceCreateTask {

    private final EffectiveUserService effectiveUserService;
    private final SprintDao sprintDao;
    private final TaskDao taskDao;
    private final GroupMemberDao groupMemberDao;
    private final TaskActivityLogService taskActivityLogService;

    public ServiceCreateTask(
        EffectiveUserService effectiveUserService,
        SprintDao sprintDao,
        TaskDao taskDao,
        GroupMemberDao groupMemberDao,
        TaskActivityLogService taskActivityLogService
    ) {
        this.effectiveUserService = effectiveUserService;
        this.sprintDao = sprintDao;
        this.taskDao = taskDao;
        this.groupMemberDao = groupMemberDao;
        this.taskActivityLogService = taskActivityLogService;
    }

    @Transactional
    public ResponsePostTask execute(RequestPostTask request, User caller) {

        User user = effectiveUserService.resolveOwner(caller, request.getUser());

        Sprint sprint = sprintDao.findById(request.getSprint())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00012));

        effectiveUserService.assertSprintAccess(caller, sprint);

        if (!sprint.getUser().getId().equals(user.getId())) {
            throw new OperationException(EnumMessageOperation.OEX00031);
        }

        TaskUtils.assertSprintAcceptsTaskChanges(sprint);

        SystemUtils.ScheduleDateTimes schedule = SystemUtils.requireValidScheduleForCreate(
            request.getStartDate(),
            request.getDueDate()
        );

        EnumTaskPriority priority = EnumTaskPriority.valueOf(request.getPriority().toUpperCase());
        String trimmedTitle = request.getTitle().trim();
        String description = request.getDescription() == null || request.getDescription().isBlank()
            ? null
            : request.getDescription().trim();

        if (taskDao.existsBySprint_IdAndTitleIgnoreCase(sprint.getId(), trimmedTitle)) {
            throw new OperationException(EnumMessageOperation.OEX00032);
        }

        Task task = new Task(user, sprint, trimmedTitle, description, priority);

        if (sprint.getGroup() != null) {
            task.setGroup(sprint.getGroup());
        } else {
            groupMemberDao.findByUserId(user.getId())
                .ifPresent(membership -> task.setGroup(membership.getGroup()));
        }

        if (request.getStatus() != null) {
            EnumTaskStatus initialStatus = EnumTaskStatus.valueOf(request.getStatus().toUpperCase());
            task.setStatus(initialStatus);
            if (initialStatus == EnumTaskStatus.FINISHED) {
                task.setCompletedAt(LocalDateTime.now());
            } else {
                task.setCompletedAt(null);
            }
        }

        task.setStartDate(schedule.startDate());
        task.setDueDate(schedule.dueDate());

        taskDao.save(task);

        FieldDiff diff = FieldDiff
            .of("title", null, task.getTitle())
            .and("description", null, task.getDescription())
            .and("status", null, task.getStatus())
            .and("priority", null, task.getPriority())
            .and("startDate", null, task.getStartDate())
            .and("dueDate", null, task.getDueDate())
            .and("completedAt", null, task.getCompletedAt())
            .and("sprint", null, task.getSprint().getId());

        taskActivityLogService.record(
            task.getId(),
            caller,
            EnumTaskActivityAction.CREATED,
            EnumEntity.TASK,
            task.getId(),
            diff
        );

        return new ResponsePostTask(task);
    }
}
