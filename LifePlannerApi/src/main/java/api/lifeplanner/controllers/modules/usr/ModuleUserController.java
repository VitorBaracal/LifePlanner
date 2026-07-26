package api.lifeplanner.controllers.modules.usr;

import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.services.usr.moduleuser.webServiceGetModuleUser.handler.HandlerGetModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServiceGetModuleUser.structures.RequestGetModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServiceGetModuleUser.structures.ResponseGetModuleUser;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for user module assignment API endpoints.
 */

@RestController
public class ModuleUserController {

    private final HandlerGetModuleUser handlerGetModuleUser;

    public ModuleUserController(HandlerGetModuleUser handlerGetModuleUser) {
        this.handlerGetModuleUser = handlerGetModuleUser;
    }

    /**
     * Web Service Get ModuleUser
     */

    @GetMapping(EnumTypeEndpoint.WEB_SERVICE_GET_MODULE_USER)
    public BaseResponse<List<ResponseGetModuleUser>> getModuleUser(@RequestBody(required = false) RequestGetModuleUser request) {

        if (request == null) {
            request = new RequestGetModuleUser();
        }

        request.validate();
        Page<ResponseGetModuleUser> response = handlerGetModuleUser.execute(request);
        return BaseResponse.successPage(response);
    }
}
