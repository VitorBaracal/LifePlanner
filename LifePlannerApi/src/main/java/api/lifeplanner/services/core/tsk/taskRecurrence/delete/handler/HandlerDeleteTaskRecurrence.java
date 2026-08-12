package api.lifeplanner.services.core.tsk.taskRecurrence.delete.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.tsk.taskRecurrence.ServiceDeleteTaskRecurrence;
import api.lifeplanner.services.core.tsk.taskRecurrence.delete.structures.RequestDeleteTaskRecurrence;
import api.lifeplanner.services.core.tsk.taskRecurrence.delete.structures.ResponseDeleteTaskRecurrence;
import org.springframework.stereotype.Service;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: Event handler for DELETE TaskRecurrence (Tsk) endpoint. Delegates delete rules to {@link ServiceDeleteTaskRecurrence}.
 */

@Service
public class HandlerDeleteTaskRecurrence {

    private final ServiceDeleteTaskRecurrence serviceDeleteTaskRecurrence;

    public HandlerDeleteTaskRecurrence(ServiceDeleteTaskRecurrence serviceDeleteTaskRecurrence) {
        this.serviceDeleteTaskRecurrence = serviceDeleteTaskRecurrence;
    }

    public ResponseDeleteTaskRecurrence execute(RequestDeleteTaskRecurrence request, User caller) {
        return serviceDeleteTaskRecurrence.execute(request, caller);
    }
}
