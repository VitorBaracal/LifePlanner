package api.lifeplanner.modules.endpoints.tsk.task.finish.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.task.ServiceFinishTask;
import api.lifeplanner.modules.endpoints.tsk.task.finish.structures.RequestFinishTask;
import api.lifeplanner.modules.endpoints.tsk.task.finish.structures.ResponseFinishTask;
import org.springframework.stereotype.Service;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Event handler for finishTask (Tsk) endpoint. Delegates finish rules to {@link ServiceFinishTask}.
 */

@Service
public class HandlerFinishTask {

    private final ServiceFinishTask serviceFinishTask;

    public HandlerFinishTask(ServiceFinishTask serviceFinishTask) {
        this.serviceFinishTask = serviceFinishTask;
    }

    public ResponseFinishTask execute(RequestFinishTask request, User caller) {
        return serviceFinishTask.execute(request, caller);
    }
}
