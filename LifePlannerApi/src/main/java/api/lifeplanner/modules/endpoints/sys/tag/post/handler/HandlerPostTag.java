package api.lifeplanner.modules.endpoints.sys.tag.post.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.sys.tag.ServiceCreateTag;
import api.lifeplanner.modules.endpoints.sys.tag.post.structures.RequestPostTag;
import api.lifeplanner.modules.endpoints.sys.tag.post.structures.ResponsePostTag;
import org.springframework.stereotype.Service;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: Event handler for POST Tag (Sys) endpoint. Delegates create rules to {@link ServiceCreateTag}.
 */

@Service
public class HandlerPostTag {

    private final ServiceCreateTag serviceCreateTag;

    public HandlerPostTag(ServiceCreateTag serviceCreateTag) {
        this.serviceCreateTag = serviceCreateTag;
    }

    public ResponsePostTag execute(RequestPostTag request, User caller) {
        return serviceCreateTag.execute(request, caller);
    }
}
