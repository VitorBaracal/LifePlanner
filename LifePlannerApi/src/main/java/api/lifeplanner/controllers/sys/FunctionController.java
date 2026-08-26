package api.lifeplanner.controllers.sys;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.sys.function.get.handler.HandlerGetFunction;
import api.lifeplanner.modules.endpoints.sys.function.get.structures.RequestGetFunction;
import api.lifeplanner.modules.endpoints.sys.function.get.structures.ResponseGetFunction;
import api.lifeplanner.modules.endpoints.sys.function.post.handler.HandlerPostFunction;
import api.lifeplanner.modules.endpoints.sys.function.post.structures.RequestPostFunction;
import api.lifeplanner.modules.endpoints.sys.function.post.structures.ResponsePostFunction;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for function resource API endpoints.
 */

@RestController
public class FunctionController {

    private final HandlerGetFunction handlerGetFunction;
    private final HandlerPostFunction handlerPostFunction;

    public FunctionController(
        HandlerGetFunction handlerGetFunction,
        HandlerPostFunction handlerPostFunction
    ) {
        this.handlerGetFunction = handlerGetFunction;
        this.handlerPostFunction = handlerPostFunction;
    }

    /**
     * Web Service Get Function
     */

    @GetMapping(EnumTypeEndpoint.GET_FUNCTION)
    public BaseResponse<List<ResponseGetFunction>> getFunction(
        @RequestBody(required = false) RequestGetFunction request,
        HttpServletRequest httpRequest
    ) {
        request = RequestQueryBinder.resolve(RequestGetFunction.class, httpRequest, request);
        request.validate();
        Page<ResponseGetFunction> response = handlerGetFunction.execute(request);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post Function
     */

    @PostMapping(EnumTypeEndpoint.POST_FUNCTION)
    public BaseResponse<List<ResponsePostFunction>> postFunction(
        @RequestBody(required = false) RequestPostFunction request,
        @RequestAttribute("user") User currentUser
    ) {
        if (request == null) {
            request = new RequestPostFunction();
        }
        request.validate();
        List<ResponsePostFunction> response = handlerPostFunction.execute(request, currentUser);
        return BaseResponse.successList(response);
    }
}
