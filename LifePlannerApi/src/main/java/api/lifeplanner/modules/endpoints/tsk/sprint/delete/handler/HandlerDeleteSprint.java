package api.lifeplanner.modules.endpoints.tsk.sprint.delete.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.sprint.ServiceDeleteSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.delete.structures.RequestDeleteSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.delete.structures.ResponseDeleteSprint;
import org.springframework.stereotype.Service;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Sprint
 * Description: Event handler for DELETE Sprint (Tsk) endpoint. Delegates delete rules to {@link ServiceDeleteSprint}.
 */

@Service
public class HandlerDeleteSprint {

    private final ServiceDeleteSprint serviceDeleteSprint;

    public HandlerDeleteSprint(ServiceDeleteSprint serviceDeleteSprint) {
        this.serviceDeleteSprint = serviceDeleteSprint;
    }

    public ResponseDeleteSprint execute(RequestDeleteSprint request, User caller) {
        return serviceDeleteSprint.execute(request, caller);
    }
}
