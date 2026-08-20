package api.lifeplanner.controllers.sys;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import api.lifeplanner.modules.endpoints.sys.tag.delete.handler.HandlerDeleteTag;
import api.lifeplanner.modules.endpoints.sys.tag.delete.structures.RequestDeleteTag;
import api.lifeplanner.modules.endpoints.sys.tag.delete.structures.ResponseDeleteTag;
import api.lifeplanner.modules.endpoints.sys.tag.get.handler.HandlerGetTag;
import api.lifeplanner.modules.endpoints.sys.tag.get.structures.RequestGetTag;
import api.lifeplanner.modules.endpoints.sys.tag.get.structures.ResponseGetTag;
import api.lifeplanner.modules.endpoints.sys.tag.post.handler.HandlerPostTag;
import api.lifeplanner.modules.endpoints.sys.tag.post.structures.RequestPostTag;
import api.lifeplanner.modules.endpoints.sys.tag.post.structures.ResponsePostTag;
import api.lifeplanner.modules.endpoints.sys.tag.put.handler.HandlerPutTag;
import api.lifeplanner.modules.endpoints.sys.tag.put.structures.RequestPutTag;
import api.lifeplanner.modules.endpoints.sys.tag.put.structures.ResponsePutTag;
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

    @GetMapping(EnumTypeEndpoint.GET_TAG)
    public BaseResponse<List<ResponseGetTag>> getTag(
        @RequestBody(required = false) RequestGetTag request,
        HttpServletRequest httpRequest,
        @RequestAttribute("user") User currentUser
    ) {
        request = RequestQueryBinder.resolve(RequestGetTag.class, httpRequest, request);
        request.validate();
        Page<ResponseGetTag> response = handlerGetTag.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post Tag
     */

    @PostMapping(EnumTypeEndpoint.POST_TAG)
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

    @PutMapping(EnumTypeEndpoint.PUT_TAG)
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

    @DeleteMapping(EnumTypeEndpoint.DELETE_TAG)
    public BaseResponse<List<ResponseDeleteTag>> deleteTag(
        @RequestBody(required = true) RequestDeleteTag request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteTag response = handlerDeleteTag.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
