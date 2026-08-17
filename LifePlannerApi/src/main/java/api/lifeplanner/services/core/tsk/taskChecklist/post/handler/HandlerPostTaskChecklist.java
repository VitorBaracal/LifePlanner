package api.lifeplanner.services.core.tsk.taskChecklist.post.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.tsk.taskChecklist.ServiceCreateTaskChecklist;
import api.lifeplanner.services.core.tsk.taskChecklist.post.structures.RequestPostTaskChecklist;
import api.lifeplanner.services.core.tsk.taskChecklist.post.structures.ResponsePostTaskChecklist;
import org.springframework.stereotype.Service;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklist
 * Description: Event handler for POST TaskChecklist (Tsk) endpoint. Delegates create rules to {@link ServiceCreateTaskChecklist}.
 */

@Service
public class HandlerPostTaskChecklist {

    private final ServiceCreateTaskChecklist serviceCreateTaskChecklist;

    public HandlerPostTaskChecklist(ServiceCreateTaskChecklist serviceCreateTaskChecklist) {
        this.serviceCreateTaskChecklist = serviceCreateTaskChecklist;
    }

    public ResponsePostTaskChecklist execute(RequestPostTaskChecklist request, User caller) {
        return serviceCreateTaskChecklist.execute(request, caller);
    }
}
