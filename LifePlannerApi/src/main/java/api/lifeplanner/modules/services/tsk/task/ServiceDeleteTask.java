package api.lifeplanner.modules.services.tsk.task;

import api.lifeplanner.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskActivityLogDao;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.task.delete.structures.RequestDeleteTask;
import api.lifeplanner.modules.endpoints.tsk.task.delete.structures.ResponseDeleteTask;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Business service that deletes a task after access checks and clears its activity timeline.
 */

@Service
public class ServiceDeleteTask {

    private final TaskDao taskDao;
    private final TaskActivityLogDao taskActivityLogDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceDeleteTask(
        TaskDao taskDao,
        TaskActivityLogDao taskActivityLogDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskDao = taskDao;
        this.taskActivityLogDao = taskActivityLogDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponseDeleteTask execute(RequestDeleteTask request, User caller) {

        Task task = taskDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));

        effectiveUserService.assertTaskAccess(caller, task);

        ResponseDeleteTask response = new ResponseDeleteTask(task);

        taskActivityLogDao.deleteByTaskId(task.getId());
        taskDao.delete(task);

        return response;
    }
}
