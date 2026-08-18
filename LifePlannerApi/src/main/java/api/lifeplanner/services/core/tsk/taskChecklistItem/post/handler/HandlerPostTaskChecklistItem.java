package api.lifeplanner.services.core.tsk.taskChecklistItem.post.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.tsk.taskChecklistItem.ServiceCreateTaskChecklistItem;
import api.lifeplanner.services.core.tsk.taskChecklistItem.post.structures.RequestPostTaskChecklistItem;
import api.lifeplanner.services.core.tsk.taskChecklistItem.post.structures.ResponsePostTaskChecklistItem;
import org.springframework.stereotype.Service;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: Event handler for POST TaskChecklistItem (Tsk) endpoint. Delegates create rules to {@link ServiceCreateTaskChecklistItem}.
 */

@Service
public class HandlerPostTaskChecklistItem {

    private final ServiceCreateTaskChecklistItem serviceCreateTaskChecklistItem;

    public HandlerPostTaskChecklistItem(ServiceCreateTaskChecklistItem serviceCreateTaskChecklistItem) {
        this.serviceCreateTaskChecklistItem = serviceCreateTaskChecklistItem;
    }

    public ResponsePostTaskChecklistItem execute(RequestPostTaskChecklistItem request, User caller) {
        return serviceCreateTaskChecklistItem.execute(request, caller);
    }
}
