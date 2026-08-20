package api.lifeplanner.modules.endpoints.tsk.taskDependency.post.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.taskDependency.ServiceCreateTaskDependency;
import api.lifeplanner.modules.endpoints.tsk.taskDependency.post.structures.RequestPostTaskDependency;
import api.lifeplanner.modules.endpoints.tsk.taskDependency.post.structures.ResponsePostTaskDependency;
import org.springframework.stereotype.Service;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: Event handler for POST TaskDependency (Tsk) endpoint. Delegates create rules to {@link ServiceCreateTaskDependency}.
 */

@Service
public class HandlerPostTaskDependency {

    private final ServiceCreateTaskDependency serviceCreateTaskDependency;

    public HandlerPostTaskDependency(ServiceCreateTaskDependency serviceCreateTaskDependency) {
        this.serviceCreateTaskDependency = serviceCreateTaskDependency;
    }

    public ResponsePostTaskDependency execute(RequestPostTaskDependency request, User caller) {
        return serviceCreateTaskDependency.execute(request, caller);
    }
}
