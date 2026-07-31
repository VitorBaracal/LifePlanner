package api.lifeplanner.controllers.modules.usr;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.models.structures.filters.RequestQueryBinder;
import api.lifeplanner.services.usr.usergroup.webServiceDeleteGroup.handler.HandlerDeleteGroup;
import api.lifeplanner.services.usr.usergroup.webServiceDeleteGroup.structures.RequestDeleteGroup;
import api.lifeplanner.services.usr.usergroup.webServiceDeleteGroup.structures.ResponseDeleteGroup;
import api.lifeplanner.services.usr.usergroup.webServiceGetGroup.handler.HandlerGetGroup;
import api.lifeplanner.services.usr.usergroup.webServiceGetGroup.structures.RequestGetGroup;
import api.lifeplanner.services.usr.usergroup.webServiceGetGroup.structures.ResponseGetGroup;
import api.lifeplanner.services.usr.usergroup.webServicePostGroup.handler.HandlerPostGroup;
import api.lifeplanner.services.usr.usergroup.webServicePostGroup.structures.RequestPostGroup;
import api.lifeplanner.services.usr.usergroup.webServicePostGroup.structures.ResponsePostGroup;
import api.lifeplanner.services.usr.usergroup.webServicePutGroup.handler.HandlerPutGroup;
import api.lifeplanner.services.usr.usergroup.webServicePutGroup.structures.RequestPutGroup;
import api.lifeplanner.services.usr.usergroup.webServicePutGroup.structures.ResponsePutGroup;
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
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for Group resource API endpoints.
 */

@RestController
public class GroupController {

    private final HandlerGetGroup handlerGetGroup;
    private final HandlerPostGroup handlerPostGroup;
    private final HandlerPutGroup handlerPutGroup;
    private final HandlerDeleteGroup handlerDeleteGroup;

    public GroupController(
        HandlerGetGroup handlerGetGroup,
        HandlerPostGroup handlerPostGroup,
        HandlerPutGroup handlerPutGroup,
        HandlerDeleteGroup handlerDeleteGroup
    ) {
        this.handlerGetGroup = handlerGetGroup;
        this.handlerPostGroup = handlerPostGroup;
        this.handlerPutGroup = handlerPutGroup;
        this.handlerDeleteGroup = handlerDeleteGroup;
    }

    /**
     * Web Service Get Group
     */

    @GetMapping(EnumTypeEndpoint.WEB_SERVICE_GET_GROUP)
    public BaseResponse<List<ResponseGetGroup>> getGroup(
        @RequestBody(required = false) RequestGetGroup request,
        HttpServletRequest httpRequest,
        @RequestAttribute("user") User currentUser
    ) {
        if (request == null) {
            request = RequestQueryBinder.fromQuery(RequestGetGroup.class, httpRequest);
        }
        request.validate();
        Page<ResponseGetGroup> response = handlerGetGroup.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post Group
     */

    @PostMapping(EnumTypeEndpoint.WEB_SERVICE_POST_GROUP)
    public BaseResponse<List<ResponsePostGroup>> postGroup(
        @RequestBody(required = true) RequestPostGroup request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePostGroup response = handlerPostGroup.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Put Group
     */
    @PutMapping(EnumTypeEndpoint.WEB_SERVICE_PUT_GROUP)
    public BaseResponse<List<ResponsePutGroup>> putGroup(
        @RequestBody(required = true) RequestPutGroup request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePutGroup response = handlerPutGroup.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete Group
     */
    @DeleteMapping(EnumTypeEndpoint.WEB_SERVICE_DELETE_GROUP)
    public BaseResponse<List<ResponseDeleteGroup>> deleteGroup(
        @RequestBody(required = true) RequestDeleteGroup request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteGroup response = handlerDeleteGroup.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
