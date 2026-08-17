package api.lifeplanner.services.business.tsk.taskChecklist;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistDao;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.tsk.TaskChecklist;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskChecklist.post.structures.RequestPostTaskChecklist;
import api.lifeplanner.services.core.tsk.taskChecklist.post.structures.ResponsePostTaskChecklist;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklist
 * Description: Business service that creates a checklist on a task after access checks.
 */

@Service
public class ServiceCreateTaskChecklist {

    private final TaskDao taskDao;
    private final TaskChecklistDao taskChecklistDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceCreateTaskChecklist(
        TaskDao taskDao,
        TaskChecklistDao taskChecklistDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskDao = taskDao;
        this.taskChecklistDao = taskChecklistDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponsePostTaskChecklist execute(RequestPostTaskChecklist request, User caller) {

        Task task = taskDao.findById(request.getTask())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));

        effectiveUserService.assertTaskAccess(caller, task);

        Integer position = request.getPosition();
        if (position == null) {
            position = taskChecklistDao.findMaxPositionByTaskId(task.getId()) + 1;
        }

        TaskChecklist checklist = new TaskChecklist(task, caller, request.getName(), position);
        taskChecklistDao.save(checklist);

        return new ResponsePostTaskChecklist(checklist);
    }
}
