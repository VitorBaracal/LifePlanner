package api.lifeplanner.modules.endpoints.tsk.task.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.dao.modules.tsk.TaskTagDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.tsk.TaskTag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.task.get.items.ResponseGetTaskTagItem;
import api.lifeplanner.modules.endpoints.tsk.task.get.structures.RequestGetTask;
import api.lifeplanner.modules.endpoints.tsk.task.get.structures.ResponseGetTask;
import api.lifeplanner.modules.filters.tsk.FiltersTask;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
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
 * Description: Event handler for GET Task (Tsk) endpoint. Uses {@link FiltersTask} for filter specs; loads linked tags per task.
 */

@Service
public class HandlerGetTask {

    private final TaskDao taskDao;
    private final TaskTagDao taskTagDao;
    private final FiltersTask filtersTask;

    public HandlerGetTask(TaskDao taskDao, TaskTagDao taskTagDao, FiltersTask filtersTask) {
        this.taskDao = taskDao;
        this.taskTagDao = taskTagDao;
        this.filtersTask = filtersTask;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetTask> execute(RequestGetTask request, User caller) {

        Page<Task> page = SpecBuilder.findAll(
            taskDao,
            filtersTask.build(request, caller),
            request.getPagination(),
            Sort.by("id").ascending()
        );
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
            Long task = taskTag.getTask().getId();
            tagsByTaskId.computeIfAbsent(task, ignored -> new ArrayList<>())
                .add(new ResponseGetTaskTagItem(taskTag.getTag()));
        }

        return tagsByTaskId;
    }
}
