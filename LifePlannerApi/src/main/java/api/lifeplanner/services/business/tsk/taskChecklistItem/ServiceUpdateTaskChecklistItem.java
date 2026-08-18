package api.lifeplanner.services.business.tsk.taskChecklistItem;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistItemDao;
import api.lifeplanner.models.entities.modules.tsk.TaskChecklistItem;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskChecklistItem.put.structures.RequestPutTaskChecklistItem;
import api.lifeplanner.services.core.tsk.taskChecklistItem.put.structures.ResponsePutTaskChecklistItem;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: Business service that updates a checklist item after access checks.
 */

@Service
public class ServiceUpdateTaskChecklistItem {

    private final TaskChecklistItemDao taskChecklistItemDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceUpdateTaskChecklistItem(
        TaskChecklistItemDao taskChecklistItemDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskChecklistItemDao = taskChecklistItemDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponsePutTaskChecklistItem execute(RequestPutTaskChecklistItem request, User caller) {

        TaskChecklistItem item = taskChecklistItemDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00058));

        effectiveUserService.assertTaskAccess(caller, item.getChecklist().getTask());

        if (request.getTitle() != null) {
            item.setTitle(request.getTitle());
        }

        if (request.getPosition() != null) {
            item.setPosition(request.getPosition());
        }

        if (request.getChecked() != null) {
            item.setChecked(request.getChecked());
            item.setCheckedAt(request.getChecked() ? LocalDateTime.now() : null);
        }

        taskChecklistItemDao.save(item);

        return new ResponsePutTaskChecklistItem(item);
    }
}
