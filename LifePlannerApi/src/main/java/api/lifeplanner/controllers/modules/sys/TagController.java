package api.lifeplanner.controllers.modules.sys;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.models.structures.filters.RequestQueryBinder;
import api.lifeplanner.services.sys.tag.webServiceDeleteTag.handler.HandlerDeleteTag;
import api.lifeplanner.services.sys.tag.webServiceDeleteTag.structures.RequestDeleteTag;
import api.lifeplanner.services.sys.tag.webServiceDeleteTag.structures.ResponseDeleteTag;
import api.lifeplanner.services.sys.tag.webServiceGetTag.handler.HandlerGetTag;
import api.lifeplanner.services.sys.tag.webServiceGetTag.structures.RequestGetTag;
import api.lifeplanner.services.sys.tag.webServiceGetTag.structures.ResponseGetTag;
import api.lifeplanner.services.sys.tag.webServicePostTag.handler.HandlerPostTag;
import api.lifeplanner.services.sys.tag.webServicePostTag.structures.RequestPostTag;
import api.lifeplanner.services.sys.tag.webServicePostTag.structures.ResponsePostTag;
import api.lifeplanner.services.sys.tag.webServicePutTag.handler.HandlerPutTag;
import api.lifeplanner.services.sys.tag.webServicePutTag.structures.RequestPutTag;
import api.lifeplanner.services.sys.tag.webServicePutTag.structures.ResponsePutTag;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for tag resource API endpoints.
 */

@RestController
public class TagController {

    private final HandlerGetTag handlerGetTag;
    private final HandlerPostTag handlerPostTag;
    private final HandlerPutTag handlerPutTag;
    private final HandlerDeleteTag handlerDeleteTag;

    public TagController(
        HandlerGetTag handlerGetTag,
        HandlerPostTag handlerPostTag,
        HandlerPutTag handlerPutTag,
        HandlerDeleteTag handlerDeleteTag
    ) {
        this.handlerGetTag = handlerGetTag;
        this.handlerPostTag = handlerPostTag;
        this.handlerPutTag = handlerPutTag;
        this.handlerDeleteTag = handlerDeleteTag;
    }

    /**
     * Web Service Get Tag
     */

    @GetMapping(EnumTypeEndpoint.WEB_SERVICE_GET_TAG)
    public BaseResponse<List<ResponseGetTag>> getTag(
        @RequestBody(required = false) RequestGetTag request,
        HttpServletRequest httpRequest,
        @RequestAttribute("user") User currentUser
    ) {
        if (request == null) {
            request = RequestQueryBinder.fromQuery(RequestGetTag.class, httpRequest);
        }
        request.validate();
        Page<ResponseGetTag> response = handlerGetTag.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post Tag
     */

    @PostMapping(EnumTypeEndpoint.WEB_SERVICE_POST_TAG)
    public BaseResponse<List<ResponsePostTag>> postTag(
        @RequestBody(required = true) RequestPostTag request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePostTag response = handlerPostTag.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Put Tag
     */

    @PutMapping(EnumTypeEndpoint.WEB_SERVICE_PUT_TAG)
    public BaseResponse<List<ResponsePutTag>> putTag(
        @RequestBody(required = true) RequestPutTag request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePutTag response = handlerPutTag.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete Tag
     */

    @DeleteMapping(EnumTypeEndpoint.WEB_SERVICE_DELETE_TAG)
    public BaseResponse<List<ResponseDeleteTag>> deleteTag(
        @RequestBody(required = true) RequestDeleteTag request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteTag response = handlerDeleteTag.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
