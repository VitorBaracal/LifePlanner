package api.lifeplanner.modules.endpoints.tsk.task.put.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.task.ServiceUpdateTask;
import api.lifeplanner.modules.endpoints.tsk.task.put.structures.RequestPutTask;
import api.lifeplanner.modules.endpoints.tsk.task.put.structures.ResponsePutTask;
import org.springframework.stereotype.Service;

/**
 * Created at: 13/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Event handler for PUT Task (Tsk) endpoint. Delegates update rules to {@link ServiceUpdateTask}.
 */

@Service
public class HandlerPutTask {

    private final ServiceUpdateTask serviceUpdateTask;

    public HandlerPutTask(ServiceUpdateTask serviceUpdateTask) {
        this.serviceUpdateTask = serviceUpdateTask;
    }

    public ResponsePutTask execute(RequestPutTask request, User caller) {
        return serviceUpdateTask.execute(request, caller);
    }
}
