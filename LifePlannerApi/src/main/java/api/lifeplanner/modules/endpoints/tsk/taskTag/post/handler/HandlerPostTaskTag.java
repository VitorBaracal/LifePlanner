package api.lifeplanner.modules.endpoints.tsk.taskTag.post.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.tsk.taskTag.ServiceCreateTaskTag;
import api.lifeplanner.modules.endpoints.tsk.taskTag.post.structures.RequestPostTaskTag;
import api.lifeplanner.modules.endpoints.tsk.taskTag.post.structures.ResponsePostTaskTag;
import org.springframework.stereotype.Service;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskTag
 * Description: Event handler for POST TaskTag (Tsk) endpoint. Delegates create rules to {@link ServiceCreateTaskTag}.
 */

@Service
public class HandlerPostTaskTag {

    private final ServiceCreateTaskTag serviceCreateTaskTag;

    public HandlerPostTaskTag(ServiceCreateTaskTag serviceCreateTaskTag) {
        this.serviceCreateTaskTag = serviceCreateTaskTag;
    }

    public ResponsePostTaskTag execute(RequestPostTaskTag request, User caller) {
        return serviceCreateTaskTag.execute(request, caller);
    }
}
