package api.lifeplanner.modules.endpoints.tsk.taskDependency.delete.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.taskDependency.ServiceDeleteTaskDependency;
import api.lifeplanner.modules.endpoints.tsk.taskDependency.delete.structures.RequestDeleteTaskDependency;
import api.lifeplanner.modules.endpoints.tsk.taskDependency.delete.structures.ResponseDeleteTaskDependency;
import org.springframework.stereotype.Service;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: Event handler for DELETE TaskDependency (Tsk) endpoint. Delegates delete rules to {@link ServiceDeleteTaskDependency}.
 */

@Service
public class HandlerDeleteTaskDependency {

    private final ServiceDeleteTaskDependency serviceDeleteTaskDependency;

    public HandlerDeleteTaskDependency(ServiceDeleteTaskDependency serviceDeleteTaskDependency) {
        this.serviceDeleteTaskDependency = serviceDeleteTaskDependency;
    }

    public ResponseDeleteTaskDependency execute(RequestDeleteTaskDependency request, User caller) {
        return serviceDeleteTaskDependency.execute(request, caller);
    }
}
