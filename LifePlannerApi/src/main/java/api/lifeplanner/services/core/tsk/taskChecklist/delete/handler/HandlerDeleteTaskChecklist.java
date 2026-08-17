package api.lifeplanner.services.core.tsk.taskChecklist.delete.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.tsk.taskChecklist.ServiceDeleteTaskChecklist;
import api.lifeplanner.services.core.tsk.taskChecklist.delete.structures.RequestDeleteTaskChecklist;
import api.lifeplanner.services.core.tsk.taskChecklist.delete.structures.ResponseDeleteTaskChecklist;
import org.springframework.stereotype.Service;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklist
 * Description: Event handler for DELETE TaskChecklist (Tsk) endpoint. Delegates delete rules to {@link ServiceDeleteTaskChecklist}.
 */

@Service
public class HandlerDeleteTaskChecklist {

    private final ServiceDeleteTaskChecklist serviceDeleteTaskChecklist;

    public HandlerDeleteTaskChecklist(ServiceDeleteTaskChecklist serviceDeleteTaskChecklist) {
        this.serviceDeleteTaskChecklist = serviceDeleteTaskChecklist;
    }

    public ResponseDeleteTaskChecklist execute(RequestDeleteTaskChecklist request, User caller) {
        return serviceDeleteTaskChecklist.execute(request, caller);
    }
}
