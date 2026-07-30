package api.lifeplanner.services.tsk.task.webServiceDeleteTask.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.tsk.task.webServiceDeleteTask.structures.RequestDeleteTask;
import api.lifeplanner.services.tsk.task.webServiceDeleteTask.structures.ResponseDeleteTask;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 13/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Event handler for DELETE Task (Tsk) endpoint. Loads the Task by id, deletes it, and returns the previous state; throws OperationException if not found.
 */

@Service
public class HandlerDeleteTask {

    private final TaskDao taskDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerDeleteTask(TaskDao taskDao, EffectiveUserService effectiveUserService) {
        this.taskDao = taskDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponseDeleteTask execute(RequestDeleteTask request, User caller) {

        Task task = taskDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));

        effectiveUserService.assertTaskAccess(caller, task);

        ResponseDeleteTask response = new ResponseDeleteTask(task);
        taskDao.delete(task);
        return response;
    }
}
