package api.lifeplanner.controllers.usr;

import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import api.lifeplanner.modules.endpoints.usr.moduleUser.delete.handler.HandlerDeleteModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.delete.structures.RequestDeleteModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.delete.structures.ResponseDeleteModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.get.handler.HandlerGetModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.get.structures.RequestGetModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.get.structures.ResponseGetModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.post.handler.HandlerPostModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.post.structures.RequestPostModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.post.structures.ResponsePostModuleUser;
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

    @GetMapping(EnumTypeEndpoint.GET_MODULE_USER)
    public BaseResponse<List<ResponseGetModuleUser>> getModuleUser(
        @RequestBody(required = false) RequestGetModuleUser request,
        HttpServletRequest httpRequest
    ) {

        request = RequestQueryBinder.resolve(RequestGetModuleUser.class, httpRequest, request);
        request.validate();
        Page<ResponseGetModuleUser> response = handlerGetModuleUser.execute(request);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post ModuleUser
     */

    @PostMapping(EnumTypeEndpoint.POST_MODULE_USER)
    public BaseResponse<List<ResponsePostModuleUser>> postModuleUser(@RequestBody(required = true) RequestPostModuleUser request) {

        request.validate();
        List<ResponsePostModuleUser> response = handlerPostModuleUser.execute(request);
        return BaseResponse.successList(response);
    }

    /**
     * Web Service Delete ModuleUser
     */

    @DeleteMapping(EnumTypeEndpoint.DELETE_MODULE_USER)
    public BaseResponse<List<ResponseDeleteModuleUser>> deleteModuleUser(@RequestBody(required = true) RequestDeleteModuleUser request) {

        request.validate();
        ResponseDeleteModuleUser response = handlerDeleteModuleUser.execute(request);
        return BaseResponse.successList(List.of(response));
    }
}
