package api.lifeplanner.controllers.usr;

import api.lifeplanner.modules.endpoints.usr.userFunction.get.handler.HandlerGetUserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.get.structures.RequestGetUserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.get.structures.ResponseGetUserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.post.handler.HandlerPostUserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.post.structures.RequestPostUserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.post.structures.ResponsePostUserFunction;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for user function assignment API endpoints.
 */

@RestController
public class UserFunctionController {

    private final HandlerGetUserFunction handlerGetUserFunction;
    private final HandlerPostUserFunction handlerPostUserFunction;

    public UserFunctionController(
        HandlerGetUserFunction handlerGetUserFunction,
        HandlerPostUserFunction handlerPostUserFunction
    ) {
        this.handlerGetUserFunction = handlerGetUserFunction;
        this.handlerPostUserFunction = handlerPostUserFunction;
    }

    /**
     * Web Service Get UserFunction
     */

    @GetMapping(EnumTypeEndpoint.GET_USER_FUNCTION)
    public BaseResponse<List<ResponseGetUserFunction>> getUserFunction(
        @RequestBody(required = false) RequestGetUserFunction request,
        HttpServletRequest httpRequest
    ) {
        request = RequestQueryBinder.resolve(RequestGetUserFunction.class, httpRequest, request);
        request.validate();
        Page<ResponseGetUserFunction> response = handlerGetUserFunction.execute(request);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post UserFunction
     */

    @PostMapping(EnumTypeEndpoint.POST_USER_FUNCTION)
    public BaseResponse<List<ResponsePostUserFunction>> postUserFunction(@RequestBody(required = true) RequestPostUserFunction request) {
        request.validate();
        List<ResponsePostUserFunction> response = handlerPostUserFunction.execute(request);
        return BaseResponse.successList(response);
    }
}
