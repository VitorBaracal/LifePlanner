package api.lifeplanner.services.tsk.taskdependency.webServiceDeleteTaskDependency.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDependencyDao;
import api.lifeplanner.models.entities.modules.tsk.TaskDependency;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.modules.TaskDependencyUtils;
import api.lifeplanner.services.tsk.taskdependency.webServiceDeleteTaskDependency.structures.RequestDeleteTaskDependency;
import api.lifeplanner.services.tsk.taskdependency.webServiceDeleteTaskDependency.structures.ResponseDeleteTaskDependency;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: Event handler for DELETE TaskDependency (Tsk) endpoint.
 */

@Service
public class HandlerDeleteTaskDependency {

    private final TaskDependencyDao taskDependencyDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerDeleteTaskDependency(
        TaskDependencyDao taskDependencyDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskDependencyDao = taskDependencyDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponseDeleteTaskDependency execute(RequestDeleteTaskDependency request, User caller) {

        TaskDependency taskDependency = taskDependencyDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00043));

        effectiveUserService.assertTaskAccess(caller, taskDependency.getOriginTask());
        effectiveUserService.assertTaskAccess(caller, taskDependency.getTargetTask());

        ResponseDeleteTaskDependency response = new ResponseDeleteTaskDependency(taskDependency);

        TaskDependencyUtils.deleteDependencies(taskDependencyDao, List.of(taskDependency));

        return response;
    }
}
