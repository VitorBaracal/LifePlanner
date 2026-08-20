package api.lifeplanner.modules.endpoints.tsk.task.delete.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.task.ServiceDeleteTask;
import api.lifeplanner.modules.endpoints.tsk.task.delete.structures.RequestDeleteTask;
import api.lifeplanner.modules.endpoints.tsk.task.delete.structures.ResponseDeleteTask;
import org.springframework.stereotype.Service;

/**
 * Created at: 13/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Event handler for DELETE Task (Tsk) endpoint. Delegates delete rules to {@link ServiceDeleteTask}.
 */

@Service
public class HandlerDeleteTask {

    private final ServiceDeleteTask serviceDeleteTask;

    public HandlerDeleteTask(ServiceDeleteTask serviceDeleteTask) {
        this.serviceDeleteTask = serviceDeleteTask;
    }

    public ResponseDeleteTask execute(RequestDeleteTask request, User caller) {
        return serviceDeleteTask.execute(request, caller);
    }
}
