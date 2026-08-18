package api.lifeplanner.services.business.tsk.taskChecklistItem;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistDao;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistItemDao;
import api.lifeplanner.models.entities.modules.tsk.TaskChecklist;
import api.lifeplanner.models.entities.modules.tsk.TaskChecklistItem;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskChecklistItem.post.structures.RequestPostTaskChecklistItem;
import api.lifeplanner.services.core.tsk.taskChecklistItem.post.structures.ResponsePostTaskChecklistItem;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: Business service that creates a checklist item after access checks.
 */

@Service
public class ServiceCreateTaskChecklistItem {

    private final TaskChecklistDao taskChecklistDao;
    private final TaskChecklistItemDao taskChecklistItemDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceCreateTaskChecklistItem(
        TaskChecklistDao taskChecklistDao,
        TaskChecklistItemDao taskChecklistItemDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskChecklistDao = taskChecklistDao;
        this.taskChecklistItemDao = taskChecklistItemDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponsePostTaskChecklistItem execute(RequestPostTaskChecklistItem request, User caller) {

        TaskChecklist checklist = taskChecklistDao.findById(request.getChecklist())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00057));

        effectiveUserService.assertTaskAccess(caller, checklist.getTask());

        Integer position = request.getPosition();
        if (position == null) {
            position = taskChecklistItemDao.findMaxPositionByChecklistId(checklist.getId()) + 1;
        }

        TaskChecklistItem item = new TaskChecklistItem(checklist, caller, request.getTitle(), position);
        taskChecklistItemDao.save(item);

        return new ResponsePostTaskChecklistItem(item);
    }
}
