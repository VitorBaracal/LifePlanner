package api.lifeplanner.services.core.tsk.taskTag.delete.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.business.tsk.taskTag.ServiceDeleteTaskTag;
import api.lifeplanner.services.core.tsk.taskTag.delete.structures.RequestDeleteTaskTag;
import api.lifeplanner.services.core.tsk.taskTag.delete.structures.ResponseDeleteTaskTag;
import org.springframework.stereotype.Service;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskTag
 * Description: Event handler for DELETE TaskTag (Tsk) endpoint. Delegates delete rules to {@link ServiceDeleteTaskTag}.
 */

@Service
public class HandlerDeleteTaskTag {

    private final ServiceDeleteTaskTag serviceDeleteTaskTag;

    public HandlerDeleteTaskTag(ServiceDeleteTaskTag serviceDeleteTaskTag) {
        this.serviceDeleteTaskTag = serviceDeleteTaskTag;
    }

    public ResponseDeleteTaskTag execute(RequestDeleteTaskTag request, User caller) {
        return serviceDeleteTaskTag.execute(request, caller);
    }
}
