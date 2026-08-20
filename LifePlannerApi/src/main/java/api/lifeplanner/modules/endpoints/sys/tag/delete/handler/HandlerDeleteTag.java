package api.lifeplanner.modules.endpoints.sys.tag.delete.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.sys.tag.ServiceDeleteTag;
import api.lifeplanner.modules.endpoints.sys.tag.delete.structures.RequestDeleteTag;
import api.lifeplanner.modules.endpoints.sys.tag.delete.structures.ResponseDeleteTag;
import org.springframework.stereotype.Service;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: Event handler for DELETE Tag (Sys) endpoint. Delegates delete and access checks to {@link ServiceDeleteTag}.
 */

@Service
public class HandlerDeleteTag {

    private final ServiceDeleteTag serviceDeleteTag;

    public HandlerDeleteTag(ServiceDeleteTag serviceDeleteTag) {
        this.serviceDeleteTag = serviceDeleteTag;
    }

    public ResponseDeleteTag execute(RequestDeleteTag request, User caller) {
        return serviceDeleteTag.execute(request, caller);
    }
}
