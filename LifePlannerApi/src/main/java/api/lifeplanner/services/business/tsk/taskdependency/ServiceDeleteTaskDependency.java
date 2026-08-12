package api.lifeplanner.services.business.tsk.taskdependency;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDependencyDao;
import api.lifeplanner.models.entities.modules.tsk.TaskDependency;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskdependency.delete.structures.RequestDeleteTaskDependency;
import api.lifeplanner.services.core.tsk.taskdependency.delete.structures.ResponseDeleteTaskDependency;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.utils.modules.TaskDependencyUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: Business service that deletes a task dependency after access checks.
 */

@Service
public class ServiceDeleteTaskDependency {

    private final TaskDependencyDao taskDependencyDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceDeleteTaskDependency(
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
