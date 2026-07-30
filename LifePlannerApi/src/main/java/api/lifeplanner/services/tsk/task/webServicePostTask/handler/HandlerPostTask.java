package api.lifeplanner.services.tsk.task.webServicePostTask.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.SprintDao;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.tsk.Sprint;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.modules.TaskUtils;
import api.lifeplanner.models.utils.shared.SystemUtils;
import api.lifeplanner.services.tsk.task.webServicePostTask.structures.RequestPostTask;
import api.lifeplanner.services.tsk.task.webServicePostTask.structures.ResponsePostTask;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Created at: 13/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Event handler for POST Task (Tsk) endpoint. Validates input, resolves owner, enforces sprint access, rejects finished sprints, title unique per sprint (case-insensitive); when initial status is FINISHED, {@code completedAt} is set to now.
 */

@Service
public class HandlerPostTask {

    private final EffectiveUserService effectiveUserService;
    private final SprintDao sprintDao;
    private final TaskDao taskDao;
    private final GroupMemberDao groupMemberDao;

    public HandlerPostTask(
        EffectiveUserService effectiveUserService,
        SprintDao sprintDao,
        TaskDao taskDao,
        GroupMemberDao groupMemberDao
    ) {
        this.effectiveUserService = effectiveUserService;
        this.sprintDao = sprintDao;
        this.taskDao = taskDao;
        this.groupMemberDao = groupMemberDao;
    }

    @Transactional
    public ResponsePostTask execute(RequestPostTask request, User caller) {

        User user = effectiveUserService.resolveOwner(caller, request.getUserId());

        Sprint sprint = sprintDao.findById(request.getSprintId())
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
        return new ResponsePostTask(task);
    }
}
