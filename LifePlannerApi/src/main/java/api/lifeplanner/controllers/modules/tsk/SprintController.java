package api.lifeplanner.controllers.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.services.tsk.sprint.webServiceGetSprint.handler.HandlerGetSprint;
import api.lifeplanner.services.tsk.sprint.webServiceGetSprint.structures.RequestGetSprint;
import api.lifeplanner.services.tsk.sprint.webServiceGetSprint.structures.ResponseGetSprint;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for sprint resource API endpoints.
 */

@RestController
public class SprintController {

    private final HandlerGetSprint handlerGetSprint;

    public SprintController(HandlerGetSprint handlerGetSprint) {
        this.handlerGetSprint = handlerGetSprint;
    }

    /**
     * Web Service Get Sprint
     */

    @GetMapping(EnumTypeEndpoint.WEB_SERVICE_GET_SPRINT)
    public BaseResponse<List<ResponseGetSprint>> getSprint(
        @RequestBody(required = false) RequestGetSprint request,
        @RequestAttribute("user") User currentUser
    ) {
        if (request == null) {
            request = new RequestGetSprint();
        }
        request.validate();
        Page<ResponseGetSprint> response = handlerGetSprint.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }
}
