package api.lifeplanner.modules.endpoints.sys.tag.put.handler;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.services.sys.tag.ServiceUpdateTag;
import api.lifeplanner.modules.endpoints.sys.tag.put.structures.RequestPutTag;
import api.lifeplanner.modules.endpoints.sys.tag.put.structures.ResponsePutTag;
import org.springframework.stereotype.Service;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: Event handler for PUT Tag (Sys) endpoint. Delegates update rules to {@link ServiceUpdateTag}.
 */

@Service
public class HandlerPutTag {

    private final ServiceUpdateTag serviceUpdateTag;

    public HandlerPutTag(ServiceUpdateTag serviceUpdateTag) {
        this.serviceUpdateTag = serviceUpdateTag;
    }

    public ResponsePutTag execute(RequestPutTag request, User caller) {
        return serviceUpdateTag.execute(request, caller);
    }
}
