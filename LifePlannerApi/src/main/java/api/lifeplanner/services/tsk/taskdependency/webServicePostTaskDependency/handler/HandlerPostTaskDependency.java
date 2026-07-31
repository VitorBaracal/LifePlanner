package api.lifeplanner.services.tsk.taskdependency.webServicePostTaskDependency.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.dao.modules.tsk.TaskDependencyDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.tsk.TaskDependency;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskDependencyType;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.modules.TaskDependencyUtils;
import api.lifeplanner.models.utils.modules.TaskUtils;
import api.lifeplanner.services.tsk.taskdependency.webServicePostTaskDependency.structures.RequestPostTaskDependency;
import api.lifeplanner.services.tsk.taskdependency.webServicePostTaskDependency.structures.ResponsePostTaskDependency;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: Event handler for POST TaskDependency (Tsk) endpoint. Links two tasks with a typed dependency.
 */

@Service
public class HandlerPostTaskDependency {

    private final TaskDao taskDao;
    private final TaskDependencyDao taskDependencyDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerPostTaskDependency(
        TaskDao taskDao,
        TaskDependencyDao taskDependencyDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskDao = taskDao;
        this.taskDependencyDao = taskDependencyDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponsePostTaskDependency execute(RequestPostTaskDependency request, User caller) {

        Task origin = taskDao.findById(request.getOriginTaskId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));

        Task target = taskDao.findById(request.getTargetTaskId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));

        effectiveUserService.assertTaskAccess(caller, origin);
        effectiveUserService.assertTaskAccess(caller, target);

        TaskUtils.assertSprintAcceptsTaskChanges(origin.getSprint());

        EnumTaskDependencyType type = EnumTaskDependencyType.valueOf(request.getType().toUpperCase());

        TaskDependencyUtils.assertValidNewDependency(taskDependencyDao, origin, target, type);

        TaskDependency taskDependency = new TaskDependency(origin, target, type, caller);
        taskDependencyDao.save(taskDependency);

        return new ResponsePostTaskDependency(taskDependency);
    }
}
