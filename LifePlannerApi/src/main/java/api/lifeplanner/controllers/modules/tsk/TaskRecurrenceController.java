package api.lifeplanner.controllers.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.models.structures.filters.RequestQueryBinder;
import api.lifeplanner.services.tsk.taskrecurrence.get.handler.HandlerGetTaskRecurrence;
import api.lifeplanner.services.tsk.taskrecurrence.get.structures.RequestGetTaskRecurrence;
import api.lifeplanner.services.tsk.taskrecurrence.get.structures.ResponseGetTaskRecurrence;
import api.lifeplanner.services.tsk.taskrecurrence.post.handler.HandlerPostTaskRecurrence;
import api.lifeplanner.services.tsk.taskrecurrence.post.structures.RequestPostTaskRecurrence;
import api.lifeplanner.services.tsk.taskrecurrence.post.structures.ResponsePostTaskRecurrence;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for task recurrence API endpoints.
 */

@RestController
public class TaskRecurrenceController {

    private final HandlerGetTaskRecurrence handlerGetTaskRecurrence;
    private final HandlerPostTaskRecurrence handlerPostTaskRecurrence;

    public TaskRecurrenceController(
        HandlerGetTaskRecurrence handlerGetTaskRecurrence,
        HandlerPostTaskRecurrence handlerPostTaskRecurrence
    ) {
        this.handlerGetTaskRecurrence = handlerGetTaskRecurrence;
        this.handlerPostTaskRecurrence = handlerPostTaskRecurrence;
    }

    /**
     * Web Service Get Task Recurrence
     */

    @GetMapping(EnumTypeEndpoint.GET_TASK_RECURRENCE)
    public BaseResponse<List<ResponseGetTaskRecurrence>> getTaskRecurrence(
        @RequestBody(required = false) RequestGetTaskRecurrence request,
        HttpServletRequest httpRequest,
        @RequestAttribute("user") User currentUser
    ) {
        request = RequestQueryBinder.resolve(RequestGetTaskRecurrence.class, httpRequest, request);
        request.validate();
        Page<ResponseGetTaskRecurrence> response = handlerGetTaskRecurrence.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post Task Recurrence
     */

    @PostMapping(EnumTypeEndpoint.POST_TASK_RECURRENCE)
    public BaseResponse<List<ResponsePostTaskRecurrence>> postTaskRecurrence(
        @RequestBody(required = true) RequestPostTaskRecurrence request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePostTaskRecurrence response = handlerPostTaskRecurrence.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}