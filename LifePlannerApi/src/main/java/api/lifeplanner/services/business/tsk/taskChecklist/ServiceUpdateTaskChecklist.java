package api.lifeplanner.services.business.tsk.taskChecklist;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistDao;
import api.lifeplanner.models.entities.modules.tsk.TaskChecklist;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskChecklist.put.structures.RequestPutTaskChecklist;
import api.lifeplanner.services.core.tsk.taskChecklist.put.structures.ResponsePutTaskChecklist;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklist
 * Description: Business service that updates a checklist after access checks.
 */

@Service
public class ServiceUpdateTaskChecklist {

    private final TaskChecklistDao taskChecklistDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceUpdateTaskChecklist(
        TaskChecklistDao taskChecklistDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskChecklistDao = taskChecklistDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponsePutTaskChecklist execute(RequestPutTaskChecklist request, User caller) {

        TaskChecklist checklist = taskChecklistDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00057));

        effectiveUserService.assertTaskAccess(caller, checklist.getTask());

        if (request.getName() != null) {
            checklist.setName(request.getName());
        }

        if (request.getPosition() != null) {
            checklist.setPosition(request.getPosition());
        }

        taskChecklistDao.save(checklist);

        return new ResponsePutTaskChecklist(checklist);
    }
}
