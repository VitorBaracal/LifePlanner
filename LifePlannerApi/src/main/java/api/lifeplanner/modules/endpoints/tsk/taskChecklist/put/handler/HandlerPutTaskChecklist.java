package api.lifeplanner.modules.endpoints.tsk.taskChecklist.put.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.taskChecklist.ServiceUpdateTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.put.structures.RequestPutTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.put.structures.ResponsePutTaskChecklist;
import org.springframework.stereotype.Service;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklist
 * Description: Event handler for PUT TaskChecklist (Tsk) endpoint. Delegates update rules to {@link ServiceUpdateTaskChecklist}.
 */

@Service
public class HandlerPutTaskChecklist {

    private final ServiceUpdateTaskChecklist serviceUpdateTaskChecklist;

    public HandlerPutTaskChecklist(ServiceUpdateTaskChecklist serviceUpdateTaskChecklist) {
        this.serviceUpdateTaskChecklist = serviceUpdateTaskChecklist;
    }

    public ResponsePutTaskChecklist execute(RequestPutTaskChecklist request, User caller) {
        return serviceUpdateTaskChecklist.execute(request, caller);
    }
}
