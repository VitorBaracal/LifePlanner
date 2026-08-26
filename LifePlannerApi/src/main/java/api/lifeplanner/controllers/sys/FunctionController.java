package api.lifeplanner.controllers.sys;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.sys.function.post.handler.HandlerPostFunction;
import api.lifeplanner.modules.endpoints.sys.function.post.structures.RequestPostFunction;
import api.lifeplanner.modules.endpoints.sys.function.post.structures.ResponsePostFunction;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for function resource API endpoints.
 */

@RestController
public class FunctionController {

    private final HandlerPostFunction handlerPostFunction;

    public FunctionController(HandlerPostFunction handlerPostFunction) {
        this.handlerPostFunction = handlerPostFunction;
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
