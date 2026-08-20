package api.lifeplanner.modules.endpoints.tsk.taskRecurrence.put.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.taskRecurrence.ServiceUpdateTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.put.structures.RequestPutTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.put.structures.ResponsePutTaskRecurrence;
import org.springframework.stereotype.Service;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: Event handler for PUT TaskRecurrence (Tsk) endpoint. Delegates update rules to {@link ServiceUpdateTaskRecurrence}.
 */

@Service
public class HandlerPutTaskRecurrence {

    private final ServiceUpdateTaskRecurrence serviceUpdateTaskRecurrence;

    public HandlerPutTaskRecurrence(ServiceUpdateTaskRecurrence serviceUpdateTaskRecurrence) {
        this.serviceUpdateTaskRecurrence = serviceUpdateTaskRecurrence;
    }

    public ResponsePutTaskRecurrence execute(RequestPutTaskRecurrence request, User caller) {
        return serviceUpdateTaskRecurrence.execute(request, caller);
    }
}
