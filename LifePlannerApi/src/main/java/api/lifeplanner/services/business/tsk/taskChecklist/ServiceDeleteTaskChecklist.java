package api.lifeplanner.services.business.tsk.taskChecklist;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistDao;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistItemDao;
import api.lifeplanner.models.entities.modules.tsk.TaskChecklist;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskChecklist.delete.structures.RequestDeleteTaskChecklist;
import api.lifeplanner.services.core.tsk.taskChecklist.delete.structures.ResponseDeleteTaskChecklist;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklist
 * Description: Business service that deletes a checklist and its items after access checks.
 */

@Service
public class ServiceDeleteTaskChecklist {

    private final TaskChecklistDao taskChecklistDao;
    private final TaskChecklistItemDao taskChecklistItemDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceDeleteTaskChecklist(
        TaskChecklistDao taskChecklistDao,
        TaskChecklistItemDao taskChecklistItemDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskChecklistDao = taskChecklistDao;
        this.taskChecklistItemDao = taskChecklistItemDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponseDeleteTaskChecklist execute(RequestDeleteTaskChecklist request, User caller) {

        TaskChecklist checklist = taskChecklistDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00057));

        effectiveUserService.assertTaskAccess(caller, checklist.getTask());

        ResponseDeleteTaskChecklist response = new ResponseDeleteTaskChecklist(checklist);
        taskChecklistItemDao.deleteByChecklist_Id(checklist.getId());
        taskChecklistDao.delete(checklist);

        return response;
    }
}
