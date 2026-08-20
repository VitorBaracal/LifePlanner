package api.lifeplanner.modules.endpoints.tsk.taskRecurrence.post.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.taskRecurrence.ServiceCreateTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.post.structures.RequestPostTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.post.structures.ResponsePostTaskRecurrence;
import org.springframework.stereotype.Service;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: Event handler for POST TaskRecurrence (Tsk) endpoint. Delegates create rules to {@link ServiceCreateTaskRecurrence}.
 */

@Service
public class HandlerPostTaskRecurrence {

    private final ServiceCreateTaskRecurrence serviceCreateTaskRecurrence;

    public HandlerPostTaskRecurrence(ServiceCreateTaskRecurrence serviceCreateTaskRecurrence) {
        this.serviceCreateTaskRecurrence = serviceCreateTaskRecurrence;
    }

    public ResponsePostTaskRecurrence execute(RequestPostTaskRecurrence request, User caller) {
        return serviceCreateTaskRecurrence.execute(request, caller);
    }
}
