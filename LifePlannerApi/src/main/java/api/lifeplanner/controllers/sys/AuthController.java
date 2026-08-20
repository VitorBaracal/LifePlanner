package api.lifeplanner.controllers.sys;

import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.modules.endpoints.sys.auth.post.handler.HandlerPostAuth;
import api.lifeplanner.modules.endpoints.sys.auth.post.structures.RequestPostAuth;
import api.lifeplanner.modules.endpoints.sys.auth.post.structures.ResponsePostAuth;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for authentication API endpoints.
 */

@RestController
public class AuthController {

    private final HandlerPostAuth handlerPostAuth;

    public AuthController(HandlerPostAuth handlerPostAuth) {
        this.handlerPostAuth = handlerPostAuth;
    }

    /**
     * Web Service Post Auth
     */

    @PostMapping(EnumTypeEndpoint.AUTH)
    public BaseResponse<List<ResponsePostAuth>> postAuth(@RequestBody(required = true) RequestPostAuth request) {

        request.validate();
        ResponsePostAuth response = handlerPostAuth.execute(request);
        return BaseResponse.successList(List.of(response));
    }
}
