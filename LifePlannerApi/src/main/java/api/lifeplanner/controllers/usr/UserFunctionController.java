package api.lifeplanner.controllers.usr;

import api.lifeplanner.modules.endpoints.usr.userFunction.post.handler.HandlerPostUserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.post.structures.RequestPostUserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.post.structures.ResponsePostUserFunction;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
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

    private final HandlerPostUserFunction handlerPostUserFunction;

    public UserFunctionController(HandlerPostUserFunction handlerPostUserFunction) {
        this.handlerPostUserFunction = handlerPostUserFunction;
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
