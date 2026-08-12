package api.lifeplanner.services.core.tsk.task.post.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.tsk.task.ServiceCreateTask;
import api.lifeplanner.services.core.tsk.task.post.structures.RequestPostTask;
import api.lifeplanner.services.core.tsk.task.post.structures.ResponsePostTask;
import org.springframework.stereotype.Service;

/**
 * Created at: 13/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Event handler for POST Task (Tsk) endpoint. Delegates create rules to {@link ServiceCreateTask}.
 */

@Service
public class HandlerPostTask {

    private final ServiceCreateTask serviceCreateTask;

    public HandlerPostTask(ServiceCreateTask serviceCreateTask) {
        this.serviceCreateTask = serviceCreateTask;
    }

    public ResponsePostTask execute(RequestPostTask request, User caller) {
        return serviceCreateTask.execute(request, caller);
    }
}
