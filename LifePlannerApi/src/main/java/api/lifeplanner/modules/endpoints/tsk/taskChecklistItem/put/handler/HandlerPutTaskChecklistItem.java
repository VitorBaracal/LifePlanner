package api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.put.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.taskChecklistItem.ServiceUpdateTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.put.structures.RequestPutTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.put.structures.ResponsePutTaskChecklistItem;
import org.springframework.stereotype.Service;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: Event handler for PUT TaskChecklistItem (Tsk) endpoint. Delegates update rules to {@link ServiceUpdateTaskChecklistItem}.
 */

@Service
public class HandlerPutTaskChecklistItem {

    private final ServiceUpdateTaskChecklistItem serviceUpdateTaskChecklistItem;

    public HandlerPutTaskChecklistItem(ServiceUpdateTaskChecklistItem serviceUpdateTaskChecklistItem) {
        this.serviceUpdateTaskChecklistItem = serviceUpdateTaskChecklistItem;
    }

    public ResponsePutTaskChecklistItem execute(RequestPutTaskChecklistItem request, User caller) {
        return serviceUpdateTaskChecklistItem.execute(request, caller);
    }
}
