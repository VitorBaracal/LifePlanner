package api.lifeplanner.controllers.usr;

import api.lifeplanner.modules.endpoints.usr.user.get.structures.RequestGetUser;
import api.lifeplanner.modules.endpoints.usr.user.get.handler.HandlerGetUser;
import api.lifeplanner.modules.endpoints.usr.user.get.structures.ResponseGetUser;
import api.lifeplanner.modules.endpoints.usr.user.post.structures.RequestPostUser;
import api.lifeplanner.modules.endpoints.usr.user.post.handler.HandlerPostUser;
import api.lifeplanner.modules.endpoints.usr.user.post.structures.ResponsePostUser;
import api.lifeplanner.modules.endpoints.usr.user.put.structures.RequestPutUser;
import api.lifeplanner.modules.endpoints.usr.user.put.handler.HandlerPutUser;
import api.lifeplanner.modules.endpoints.usr.user.put.structures.ResponsePutUser;
import api.lifeplanner.modules.endpoints.usr.user.delete.structures.RequestDeleteUser;
import api.lifeplanner.modules.endpoints.usr.user.delete.handler.HandlerDeleteUser;
import api.lifeplanner.modules.endpoints.usr.user.delete.structures.ResponseDeleteUser;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;

import jakarta.servlet.http.HttpServletRequest;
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

    @GetMapping(EnumTypeEndpoint.GET_USER)
    public BaseResponse<List<ResponseGetUser>> getUser(
        @RequestBody(required = false) RequestGetUser request,
        HttpServletRequest httpRequest
    ) {

        request = RequestQueryBinder.resolve(RequestGetUser.class, httpRequest, request);
        request.validate();
        Page<ResponseGetUser> response = handlerGetUser.execute(request);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post User
     */

    @PostMapping(EnumTypeEndpoint.POST_USER)
    public BaseResponse<List<ResponsePostUser>> postUser(@RequestBody(required = true) RequestPostUser request) {

        request.validate();
        ResponsePostUser response = handlerPostUser.execute(request);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Put User
     */

    @PutMapping(EnumTypeEndpoint.PUT_USER)
    public BaseResponse<List<ResponsePutUser>> putUser(@RequestBody(required = true) RequestPutUser request) {

        request.validate();
        ResponsePutUser response = handlerPutUser.execute(request);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete User
     */

    @DeleteMapping(EnumTypeEndpoint.DELETE_USER)
    public BaseResponse<List<ResponseDeleteUser>> deleteUser(@RequestBody(required = true) RequestDeleteUser request) {

        request.validate();
        ResponseDeleteUser response = handlerDeleteUser.execute(request);
        return BaseResponse.successList(List.of(response));
    }
}
