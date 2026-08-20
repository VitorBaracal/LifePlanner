package api.lifeplanner.controllers.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.delete.handler.HandlerDeleteTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.delete.structures.RequestDeleteTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.delete.structures.ResponseDeleteTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.get.handler.HandlerGetTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.get.structures.RequestGetTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.get.structures.ResponseGetTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.post.handler.HandlerPostTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.post.structures.RequestPostTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.post.structures.ResponsePostTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.put.handler.HandlerPutTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.put.structures.RequestPutTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.put.structures.ResponsePutTaskRecurrence;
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
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for task recurrence API endpoints.
 */

@RestController
public class TaskRecurrenceController {

    private final HandlerGetTaskRecurrence handlerGetTaskRecurrence;
    private final HandlerPostTaskRecurrence handlerPostTaskRecurrence;
    private final HandlerPutTaskRecurrence handlerPutTaskRecurrence;
    private final HandlerDeleteTaskRecurrence handlerDeleteTaskRecurrence;

    public TaskRecurrenceController(
        HandlerGetTaskRecurrence handlerGetTaskRecurrence,
        HandlerPostTaskRecurrence handlerPostTaskRecurrence,
        HandlerPutTaskRecurrence handlerPutTaskRecurrence,
        HandlerDeleteTaskRecurrence handlerDeleteTaskRecurrence
    ) {
        this.handlerGetTaskRecurrence = handlerGetTaskRecurrence;
        this.handlerPostTaskRecurrence = handlerPostTaskRecurrence;
        this.handlerPutTaskRecurrence = handlerPutTaskRecurrence;
        this.handlerDeleteTaskRecurrence = handlerDeleteTaskRecurrence;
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

    /**
     * Web Service Put Task Recurrence
     */

    @PutMapping(EnumTypeEndpoint.PUT_TASK_RECURRENCE)
    public BaseResponse<List<ResponsePutTaskRecurrence>> putTaskRecurrence(
        @RequestBody(required = true) RequestPutTaskRecurrence request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePutTaskRecurrence response = handlerPutTaskRecurrence.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete Task Recurrence
     */

    @DeleteMapping(EnumTypeEndpoint.DELETE_TASK_RECURRENCE)
    public BaseResponse<List<ResponseDeleteTaskRecurrence>> deleteTaskRecurrence(
        @RequestBody(required = true) RequestDeleteTaskRecurrence request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteTaskRecurrence response = handlerDeleteTaskRecurrence.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}