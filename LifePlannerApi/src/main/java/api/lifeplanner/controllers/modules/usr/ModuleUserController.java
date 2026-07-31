package api.lifeplanner.controllers.modules.usr;

import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.models.structures.filters.RequestQueryBinder;
import api.lifeplanner.services.usr.moduleuser.webServiceDeleteModuleUser.handler.HandlerDeleteModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServiceDeleteModuleUser.structures.RequestDeleteModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServiceDeleteModuleUser.structures.ResponseDeleteModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServiceGetModuleUser.handler.HandlerGetModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServiceGetModuleUser.structures.RequestGetModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServiceGetModuleUser.structures.ResponseGetModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServicePostModuleUser.handler.HandlerPostModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServicePostModuleUser.structures.RequestPostModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServicePostModuleUser.structures.ResponsePostModuleUser;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for user module assignment API endpoints.
 */

@RestController
public class ModuleUserController {

    private final HandlerGetModuleUser handlerGetModuleUser;
    private final HandlerPostModuleUser handlerPostModuleUser;
    private final HandlerDeleteModuleUser handlerDeleteModuleUser;

    public ModuleUserController(
        HandlerGetModuleUser handlerGetModuleUser,
        HandlerPostModuleUser handlerPostModuleUser,
        HandlerDeleteModuleUser handlerDeleteModuleUser
    ) {
        this.handlerGetModuleUser = handlerGetModuleUser;
        this.handlerPostModuleUser = handlerPostModuleUser;
        this.handlerDeleteModuleUser = handlerDeleteModuleUser;
    }

    /**
     * Web Service Get ModuleUser
     */

    @GetMapping(EnumTypeEndpoint.WEB_SERVICE_GET_MODULE_USER)
    public BaseResponse<List<ResponseGetModuleUser>> getModuleUser(
        @RequestBody(required = false) RequestGetModuleUser request,
        HttpServletRequest httpRequest
    ) {

        if (request == null) {
            request = RequestQueryBinder.fromQuery(RequestGetModuleUser.class, httpRequest);
        }

        request.validate();
        Page<ResponseGetModuleUser> response = handlerGetModuleUser.execute(request);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post ModuleUser
     */

    @PostMapping(EnumTypeEndpoint.WEB_SERVICE_POST_MODULE_USER)
    public BaseResponse<List<ResponsePostModuleUser>> postModuleUser(@RequestBody(required = true) RequestPostModuleUser request) {

        request.validate();
        List<ResponsePostModuleUser> response = handlerPostModuleUser.execute(request);
        return BaseResponse.successList(response);
    }

    /**
     * Web Service Delete ModuleUser
     */

    @DeleteMapping(EnumTypeEndpoint.WEB_SERVICE_DELETE_MODULE_USER)
    public BaseResponse<List<ResponseDeleteModuleUser>> deleteModuleUser(@RequestBody(required = true) RequestDeleteModuleUser request) {

        request.validate();
        ResponseDeleteModuleUser response = handlerDeleteModuleUser.execute(request);
        return BaseResponse.successList(List.of(response));
    }
}
