package api.lifeplanner.modules.endpoints.tsk.sprint.post.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.sprint.ServiceCreateSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.post.structures.RequestPostSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.post.structures.ResponsePostSprint;
import org.springframework.stereotype.Service;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Sprint
 * Description: Event handler for POST Sprint (Tsk) endpoint. Delegates create rules to {@link ServiceCreateSprint}.
 */

@Service
public class HandlerPostSprint {

    private final ServiceCreateSprint serviceCreateSprint;

    public HandlerPostSprint(ServiceCreateSprint serviceCreateSprint) {
        this.serviceCreateSprint = serviceCreateSprint;
    }

    public ResponsePostSprint execute(RequestPostSprint request, User caller) {
        return serviceCreateSprint.execute(request, caller);
    }
}
