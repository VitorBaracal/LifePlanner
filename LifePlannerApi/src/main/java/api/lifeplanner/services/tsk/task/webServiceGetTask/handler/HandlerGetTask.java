package api.lifeplanner.services.tsk.task.webServiceGetTask.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.dao.modules.tsk.TaskTagDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.tsk.TaskTag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.services.tsk.task.webServiceGetTask.items.ResponseGetTaskTagItem;
import api.lifeplanner.services.tsk.task.webServiceGetTask.structures.RequestGetTask;
import api.lifeplanner.services.tsk.task.webServiceGetTask.structures.ResponseGetTask;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created at: 05/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Event handler for GET Task (Tsk) endpoint. Uses {@link TaskDao} with {@link SpecBuilder} and date axes; scopes non-admin callers via {@link EffectiveUserService}; loads linked tags per task.
 */

@Service
public class HandlerGetTask {

    private final TaskDao taskDao;
    private final TaskTagDao taskTagDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerGetTask(TaskDao taskDao, TaskTagDao taskTagDao, EffectiveUserService effectiveUserService) {
        this.taskDao = taskDao;
        this.taskTagDao = taskTagDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetTask> execute(RequestGetTask request, User caller) {

        Specification<Task> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(
            spec,
            effectiveUserService.resolveListFilterUserIds(caller, request.getUserId()),
            TaskDao::selectWhereUserId
        );

        spec = SpecBuilder.applyAny(spec, request.getId(), TaskDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getGroupId(), TaskDao::selectWhereGroupId);
        spec = SpecBuilder.applyAny(spec, request.getSprintId(), TaskDao::selectWhereSprintId);
        spec = SpecBuilder.applyAny(spec, request.getTitle(), TaskDao::selectWhereTitle);
        spec = SpecBuilder.applyAny(spec, request.getStatus(), s -> TaskDao.selectWhereStatus(EnumTaskStatus.valueOf(s.toUpperCase())));
        spec = SpecBuilder.applyAny(spec, request.getPriority(), p -> TaskDao.selectWherePriority(EnumTaskPriority.valueOf(p.toUpperCase())));
        spec = SpecBuilder.applyIf(spec, request.getStartDate(), TaskDao::selectWhereStartDate);
        spec = SpecBuilder.applyIf(spec, request.getDueDate(), TaskDao::selectWhereDueDate);
        spec = SpecBuilder.applyIf(spec, request.getCompletedAt(), TaskDao::selectWhereCompletedAt);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, TaskDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, TaskDao.UPDATED_DATE_AXIS);

        Page<Task> page = SpecBuilder.findAll(taskDao, spec, request.getPagination(), Sort.by("id").ascending());
        Map<Long, List<ResponseGetTaskTagItem>> tagsByTaskId = loadTagsByTaskId(page.getContent());

        return page.map(task -> new ResponseGetTask(task, tagsByTaskId.getOrDefault(task.getId(), List.of())));
    }

    private Map<Long, List<ResponseGetTaskTagItem>> loadTagsByTaskId(List<Task> tasks) {
        Map<Long, List<ResponseGetTaskTagItem>> tagsByTaskId = new HashMap<>();
        if (tasks.isEmpty()) {
            return tagsByTaskId;
        }

        List<Long> taskIds = tasks.stream().map(Task::getId).toList();
        List<TaskTag> taskTags = taskTagDao.findAllByTask_IdInFetchTag(taskIds);

        for (TaskTag taskTag : taskTags) {
            Long taskId = taskTag.getTask().getId();
            tagsByTaskId.computeIfAbsent(taskId, ignored -> new ArrayList<>())
                .add(new ResponseGetTaskTagItem(taskTag.getTag()));
        }

        return tagsByTaskId;
    }
}
