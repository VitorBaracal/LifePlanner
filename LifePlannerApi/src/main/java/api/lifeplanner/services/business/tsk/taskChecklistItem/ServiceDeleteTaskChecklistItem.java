package api.lifeplanner.services.business.tsk.taskChecklistItem;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistItemDao;
import api.lifeplanner.models.entities.modules.tsk.TaskChecklistItem;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskChecklistItem.delete.structures.RequestDeleteTaskChecklistItem;
import api.lifeplanner.services.core.tsk.taskChecklistItem.delete.structures.ResponseDeleteTaskChecklistItem;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: Business service that deletes a checklist item after access checks.
 */

@Service
public class ServiceDeleteTaskChecklistItem {

    private final TaskChecklistItemDao taskChecklistItemDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceDeleteTaskChecklistItem(
        TaskChecklistItemDao taskChecklistItemDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskChecklistItemDao = taskChecklistItemDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponseDeleteTaskChecklistItem execute(RequestDeleteTaskChecklistItem request, User caller) {

        TaskChecklistItem item = taskChecklistItemDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00058));

        effectiveUserService.assertTaskAccess(caller, item.getChecklist().getTask());

        ResponseDeleteTaskChecklistItem response = new ResponseDeleteTaskChecklistItem(item);
        taskChecklistItemDao.delete(item);

        return response;
    }
}
