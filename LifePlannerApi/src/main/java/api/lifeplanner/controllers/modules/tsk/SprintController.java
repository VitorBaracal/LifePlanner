package api.lifeplanner.controllers.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.services.tsk.sprint.webServiceGetSprint.handler.HandlerGetSprint;
import api.lifeplanner.services.tsk.sprint.webServiceGetSprint.structures.RequestGetSprint;
import api.lifeplanner.services.tsk.sprint.webServiceGetSprint.structures.ResponseGetSprint;
import api.lifeplanner.services.tsk.sprint.webServicePostSprint.handler.HandlerPostSprint;
import api.lifeplanner.services.tsk.sprint.webServicePostSprint.structures.RequestPostSprint;
import api.lifeplanner.services.tsk.sprint.webServicePostSprint.structures.ResponsePostSprint;
import api.lifeplanner.services.tsk.sprint.webServicePutSprint.handler.HandlerPutSprint;
import api.lifeplanner.services.tsk.sprint.webServicePutSprint.structures.RequestPutSprint;
import api.lifeplanner.services.tsk.sprint.webServicePutSprint.structures.ResponsePutSprint;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
    private final HandlerPostSprint handlerPostSprint;
    private final HandlerPutSprint handlerPutSprint;

    public SprintController(
        HandlerGetSprint handlerGetSprint,
        HandlerPostSprint handlerPostSprint,
        HandlerPutSprint handlerPutSprint
    ) {
        this.handlerGetSprint = handlerGetSprint;
        this.handlerPostSprint = handlerPostSprint;
        this.handlerPutSprint = handlerPutSprint;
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

    /**
     * Web Service Post Sprint
     */

    @PostMapping(EnumTypeEndpoint.WEB_SERVICE_POST_SPRINT)
    public BaseResponse<List<ResponsePostSprint>> postSprint(
        @RequestBody(required = true) RequestPostSprint request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePostSprint response = handlerPostSprint.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Put Sprint
     */

    @PutMapping(EnumTypeEndpoint.WEB_SERVICE_PUT_SPRINT)
    public BaseResponse<List<ResponsePutSprint>> putSprint(
        @RequestBody(required = true) RequestPutSprint request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePutSprint response = handlerPutSprint.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
