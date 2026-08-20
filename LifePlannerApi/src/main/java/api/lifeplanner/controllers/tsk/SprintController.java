package api.lifeplanner.controllers.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import api.lifeplanner.modules.endpoints.tsk.sprint.delete.handler.HandlerDeleteSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.delete.structures.RequestDeleteSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.delete.structures.ResponseDeleteSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.get.handler.HandlerGetSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.get.structures.RequestGetSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.get.structures.ResponseGetSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.post.handler.HandlerPostSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.post.structures.RequestPostSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.post.structures.ResponsePostSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.put.handler.HandlerPutSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.put.structures.RequestPutSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.put.structures.ResponsePutSprint;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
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
    private final HandlerDeleteSprint handlerDeleteSprint;

    public SprintController(
        HandlerGetSprint handlerGetSprint,
        HandlerPostSprint handlerPostSprint,
        HandlerPutSprint handlerPutSprint,
        HandlerDeleteSprint handlerDeleteSprint
    ) {
        this.handlerGetSprint = handlerGetSprint;
        this.handlerPostSprint = handlerPostSprint;
        this.handlerPutSprint = handlerPutSprint;
        this.handlerDeleteSprint = handlerDeleteSprint;
    }

    /**
     * Web Service Get Sprint
     */

    @GetMapping(EnumTypeEndpoint.GET_SPRINT)
    public BaseResponse<List<ResponseGetSprint>> getSprint(
        @RequestBody(required = false) RequestGetSprint request,
        HttpServletRequest httpRequest,
        @RequestAttribute("user") User currentUser
    ) {
        request = RequestQueryBinder.resolve(RequestGetSprint.class, httpRequest, request);
        request.validate();
        Page<ResponseGetSprint> response = handlerGetSprint.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post Sprint
     */

    @PostMapping(EnumTypeEndpoint.POST_SPRINT)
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

    @PutMapping(EnumTypeEndpoint.PUT_SPRINT)
    public BaseResponse<List<ResponsePutSprint>> putSprint(
        @RequestBody(required = true) RequestPutSprint request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePutSprint response = handlerPutSprint.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete Sprint
     */

    @DeleteMapping(EnumTypeEndpoint.DELETE_SPRINT)
    public BaseResponse<List<ResponseDeleteSprint>> deleteSprint(
        @RequestBody(required = true) RequestDeleteSprint request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteSprint response = handlerDeleteSprint.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
