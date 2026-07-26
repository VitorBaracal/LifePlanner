package api.lifeplanner.controllers.modules.sys;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.services.sys.tag.webServiceGetTag.handler.HandlerGetTag;
import api.lifeplanner.services.sys.tag.webServiceGetTag.structures.RequestGetTag;
import api.lifeplanner.services.sys.tag.webServiceGetTag.structures.ResponseGetTag;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for tag resource API endpoints.
 */

@RestController
public class TagController {

    private final HandlerGetTag handlerGetTag;

    public TagController(HandlerGetTag handlerGetTag) {
        this.handlerGetTag = handlerGetTag;
    }

    /**
     * Web Service Get Tag
     */

    @GetMapping(EnumTypeEndpoint.WEB_SERVICE_GET_TAG)
    public BaseResponse<List<ResponseGetTag>> getTag(
        @RequestBody(required = false) RequestGetTag request,
        @RequestAttribute("user") User currentUser
    ) {
        if (request == null) {
            request = new RequestGetTag();
        }
        request.validate();
        Page<ResponseGetTag> response = handlerGetTag.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }
}
