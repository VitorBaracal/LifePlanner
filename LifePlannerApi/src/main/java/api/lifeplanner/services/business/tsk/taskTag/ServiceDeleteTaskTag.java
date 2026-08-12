package api.lifeplanner.services.business.tsk.taskTag;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskTagDao;
import api.lifeplanner.models.entities.modules.tsk.TaskTag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskTag.delete.structures.RequestDeleteTaskTag;
import api.lifeplanner.services.core.tsk.taskTag.delete.structures.ResponseDeleteTaskTag;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskTag
 * Description: Business service that removes a task–tag link after access checks.
 */

@Service
public class ServiceDeleteTaskTag {

    private final TaskTagDao taskTagDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceDeleteTaskTag(TaskTagDao taskTagDao, EffectiveUserService effectiveUserService) {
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
