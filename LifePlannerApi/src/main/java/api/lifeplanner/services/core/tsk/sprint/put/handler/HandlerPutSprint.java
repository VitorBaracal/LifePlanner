package api.lifeplanner.services.core.tsk.sprint.put.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.tsk.sprint.ServiceUpdateSprint;
import api.lifeplanner.services.core.tsk.sprint.put.structures.RequestPutSprint;
import api.lifeplanner.services.core.tsk.sprint.put.structures.ResponsePutSprint;
import org.springframework.stereotype.Service;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Sprint
 * Description: Event handler for PUT Sprint (Tsk) endpoint. Delegates update rules to {@link ServiceUpdateSprint}.
 */

@Service
public class HandlerPutSprint {

    private final ServiceUpdateSprint serviceUpdateSprint;

    public HandlerPutSprint(ServiceUpdateSprint serviceUpdateSprint) {
        this.serviceUpdateSprint = serviceUpdateSprint;
    }

    public ResponsePutSprint execute(RequestPutSprint request, User caller) {
        return serviceUpdateSprint.execute(request, caller);
    }
}
