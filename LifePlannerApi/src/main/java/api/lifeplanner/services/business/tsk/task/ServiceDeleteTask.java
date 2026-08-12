package api.lifeplanner.services.business.tsk.task;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.task.delete.structures.RequestDeleteTask;
import api.lifeplanner.services.core.tsk.task.delete.structures.ResponseDeleteTask;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Business service that deletes a task after access checks.
 */

@Service
public class ServiceDeleteTask {

    private final TaskDao taskDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceDeleteTask(TaskDao taskDao, EffectiveUserService effectiveUserService) {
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
