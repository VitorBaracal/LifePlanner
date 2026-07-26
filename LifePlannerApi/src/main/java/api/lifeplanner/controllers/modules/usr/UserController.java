package api.lifeplanner.controllers.modules.usr;

import api.lifeplanner.services.usr.user.webservicegetuser.structures.RequestGetUser;
import api.lifeplanner.services.usr.user.webservicegetuser.handler.HandlerGetUser;
import api.lifeplanner.services.usr.user.webservicegetuser.structures.ResponseGetUser;
import api.lifeplanner.services.usr.user.webservicepostuser.structures.RequestPostUser;
import api.lifeplanner.services.usr.user.webservicepostuser.handler.HandlerPostUser;
import api.lifeplanner.services.usr.user.webservicepostuser.structures.ResponsePostUser;
import api.lifeplanner.services.usr.user.webserviceputuser.structures.RequestPutUser;
import api.lifeplanner.services.usr.user.webserviceputuser.handler.HandlerPutUser;
import api.lifeplanner.services.usr.user.webserviceputuser.structures.ResponsePutUser;
import api.lifeplanner.services.usr.user.webservicedeleteuser.structures.RequestDeleteUser;
import api.lifeplanner.services.usr.user.webservicedeleteuser.handler.HandlerDeleteUser;
import api.lifeplanner.services.usr.user.webservicedeleteuser.structures.ResponseDeleteUser;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;

import java.util.List;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimar├úes TI
 * Description: Controller for user resource API endpoints.
 */

@RestController
public class UserController {

    private final HandlerGetUser handlerGetUser;
    private final HandlerPostUser handlerPostUser;
    private final HandlerPutUser handlerPutUser;
    private final HandlerDeleteUser handlerDeleteUser;

    public UserController(HandlerGetUser handlerGetUser, HandlerPostUser handlerPostUser, HandlerPutUser handlerPutUser, HandlerDeleteUser handlerDeleteUser) {
        this.handlerGetUser = handlerGetUser;
        this.handlerPostUser = handlerPostUser;
        this.handlerPutUser = handlerPutUser;
        this.handlerDeleteUser = handlerDeleteUser;
    }

    /**
     * Web Service Get User
     */

    @GetMapping(EnumTypeEndpoint.WEB_SERVICE_GET_USER)
    public BaseResponse<List<ResponseGetUser>> getUser(@RequestBody(required = false) RequestGetUser request) {

        if (request == null) {
            request = new RequestGetUser();
        }

        request.validate();
        Page<ResponseGetUser> response = handlerGetUser.execute(request);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post User
     */

    @PostMapping(EnumTypeEndpoint.WEB_SERVICE_POST_USER)
    public BaseResponse<List<ResponsePostUser>> postUser(@RequestBody(required = true) RequestPostUser request) {

        request.validate();
        ResponsePostUser response = handlerPostUser.execute(request);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Put User
     */

    @PutMapping(EnumTypeEndpoint.WEB_SERVICE_PUT_USER)
    public BaseResponse<List<ResponsePutUser>> putUser(@RequestBody(required = true) RequestPutUser request) {

        request.validate();
        ResponsePutUser response = handlerPutUser.execute(request);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete User
     */

    @DeleteMapping(EnumTypeEndpoint.WEB_SERVICE_DELETE_USER)
    public BaseResponse<List<ResponseDeleteUser>> deleteUser(@RequestBody(required = true) RequestDeleteUser request) {

        request.validate();
        ResponseDeleteUser response = handlerDeleteUser.execute(request);
        return BaseResponse.successList(List.of(response));
    }
}
