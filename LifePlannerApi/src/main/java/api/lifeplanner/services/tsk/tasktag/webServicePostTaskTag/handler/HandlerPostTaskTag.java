package api.lifeplanner.services.tsk.tasktag.webServicePostTaskTag.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.sys.TagDao;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.dao.modules.tsk.TaskTagDao;
import api.lifeplanner.models.entities.modules.sys.Tag;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.tsk.TaskTag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.tsk.tasktag.webServicePostTaskTag.structures.RequestPostTaskTag;
import api.lifeplanner.services.tsk.tasktag.webServicePostTaskTag.structures.ResponsePostTaskTag;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskTag
 * Description: Event handler for POST TaskTag (Tsk) endpoint. Links a tag to a task for the authenticated user; enforces task/tag access and unique (task_id, tag_id).
 */

@Service
public class HandlerPostTaskTag {

    private final TaskDao taskDao;
    private final TagDao tagDao;
    private final TaskTagDao taskTagDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerPostTaskTag(TaskDao taskDao, TagDao tagDao, TaskTagDao taskTagDao, EffectiveUserService effectiveUserService) {
        this.taskDao = taskDao;
        this.tagDao = tagDao;
        this.taskTagDao = taskTagDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponsePostTaskTag execute(RequestPostTaskTag request, User caller) {

        Task task = taskDao.findById(request.getTaskId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));

        effectiveUserService.assertTaskAccess(caller, task);

        Tag tag = tagDao.findById(request.getTagId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00010));

        effectiveUserService.assertTagAccess(caller, tag);

        if (!task.getUser().getId().equals(tag.getUser().getId())) {
            throw new OperationException(EnumMessageOperation.OEX00041);
        }

        if (taskTagDao.existsByTask_IdAndTag_Id(task.getId(), tag.getId())) {
            throw new OperationException(EnumMessageOperation.OEX00040);
        }

        TaskTag taskTag = new TaskTag(task, tag, caller);
        taskTagDao.save(taskTag);

        return new ResponsePostTaskTag(taskTag);
    }
}
