package api.lifeplanner.controllers.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.delete.handler.HandlerDeleteTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.delete.structures.RequestDeleteTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.delete.structures.ResponseDeleteTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.get.handler.HandlerGetTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.get.structures.RequestGetTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.get.structures.ResponseGetTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.post.handler.HandlerPostTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.post.structures.RequestPostTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.post.structures.ResponsePostTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.put.handler.HandlerPutTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.put.structures.RequestPutTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.put.structures.ResponsePutTaskChecklist;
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
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for task checklist API endpoints.
 */

@RestController
public class TaskChecklistController {

    private final HandlerGetTaskChecklist handlerGetTaskChecklist;
    private final HandlerPostTaskChecklist handlerPostTaskChecklist;
    private final HandlerPutTaskChecklist handlerPutTaskChecklist;
    private final HandlerDeleteTaskChecklist handlerDeleteTaskChecklist;

    public TaskChecklistController(
        HandlerGetTaskChecklist handlerGetTaskChecklist,
        HandlerPostTaskChecklist handlerPostTaskChecklist,
        HandlerPutTaskChecklist handlerPutTaskChecklist,
        HandlerDeleteTaskChecklist handlerDeleteTaskChecklist
    ) {
        this.handlerGetTaskChecklist = handlerGetTaskChecklist;
        this.handlerPostTaskChecklist = handlerPostTaskChecklist;
        this.handlerPutTaskChecklist = handlerPutTaskChecklist;
        this.handlerDeleteTaskChecklist = handlerDeleteTaskChecklist;
    }

    /**
     * Web Service Get Task Checklist
     */

    @GetMapping(EnumTypeEndpoint.GET_TASK_CHECKLIST)
    public BaseResponse<List<ResponseGetTaskChecklist>> getTaskChecklist(
        @RequestBody(required = false) RequestGetTaskChecklist request,
        HttpServletRequest httpRequest,
        @RequestAttribute("user") User currentUser
    ) {
        request = RequestQueryBinder.resolve(RequestGetTaskChecklist.class, httpRequest, request);
        request.validate();
        Page<ResponseGetTaskChecklist> response = handlerGetTaskChecklist.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post Task Checklist
     */

    @PostMapping(EnumTypeEndpoint.POST_TASK_CHECKLIST)
    public BaseResponse<List<ResponsePostTaskChecklist>> postTaskChecklist(
        @RequestBody(required = true) RequestPostTaskChecklist request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePostTaskChecklist response = handlerPostTaskChecklist.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Put Task Checklist
     */

    @PutMapping(EnumTypeEndpoint.PUT_TASK_CHECKLIST)
    public BaseResponse<List<ResponsePutTaskChecklist>> putTaskChecklist(
        @RequestBody(required = true) RequestPutTaskChecklist request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePutTaskChecklist response = handlerPutTaskChecklist.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete Task Checklist
     */

    @DeleteMapping(EnumTypeEndpoint.DELETE_TASK_CHECKLIST)
    public BaseResponse<List<ResponseDeleteTaskChecklist>> deleteTaskChecklist(
        @RequestBody(required = true) RequestDeleteTaskChecklist request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteTaskChecklist response = handlerDeleteTaskChecklist.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
