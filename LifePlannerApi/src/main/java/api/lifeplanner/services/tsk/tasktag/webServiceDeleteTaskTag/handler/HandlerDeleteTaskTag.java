package api.lifeplanner.services.tsk.tasktag.webServiceDeleteTaskTag.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskTagDao;
import api.lifeplanner.models.entities.modules.tsk.TaskTag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.tsk.tasktag.webServiceDeleteTaskTag.structures.RequestDeleteTaskTag;
import api.lifeplanner.services.tsk.tasktag.webServiceDeleteTaskTag.structures.ResponseDeleteTaskTag;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskTag
 * Description: Event handler for DELETE TaskTag (Tsk) endpoint. Loads the link, enforces task access, deletes the row, and returns the previous state.
 */

@Service
public class HandlerDeleteTaskTag {

    private final TaskTagDao taskTagDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerDeleteTaskTag(TaskTagDao taskTagDao, EffectiveUserService effectiveUserService) {
        this.taskTagDao = taskTagDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponseDeleteTaskTag execute(RequestDeleteTaskTag request, User caller) {

        TaskTag taskTag = taskTagDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00039));

        effectiveUserService.assertTaskAccess(caller, taskTag.getTask());

        taskTagDao.delete(taskTag);
        return new ResponseDeleteTaskTag(taskTag);
    }
}
