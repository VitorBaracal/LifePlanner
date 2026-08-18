package api.lifeplanner.services.core.tsk.taskChecklistItem.delete.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.tsk.taskChecklistItem.ServiceDeleteTaskChecklistItem;
import api.lifeplanner.services.core.tsk.taskChecklistItem.delete.structures.RequestDeleteTaskChecklistItem;
import api.lifeplanner.services.core.tsk.taskChecklistItem.delete.structures.ResponseDeleteTaskChecklistItem;
import org.springframework.stereotype.Service;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: Event handler for DELETE TaskChecklistItem (Tsk) endpoint. Delegates delete rules to {@link ServiceDeleteTaskChecklistItem}.
 */

@Service
public class HandlerDeleteTaskChecklistItem {

    private final ServiceDeleteTaskChecklistItem serviceDeleteTaskChecklistItem;

    public HandlerDeleteTaskChecklistItem(ServiceDeleteTaskChecklistItem serviceDeleteTaskChecklistItem) {
        this.serviceDeleteTaskChecklistItem = serviceDeleteTaskChecklistItem;
    }

    public ResponseDeleteTaskChecklistItem execute(RequestDeleteTaskChecklistItem request, User caller) {
        return serviceDeleteTaskChecklistItem.execute(request, caller);
    }
}
