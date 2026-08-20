package api.lifeplanner.controllers.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.delete.handler.HandlerDeleteTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.delete.structures.RequestDeleteTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.delete.structures.ResponseDeleteTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.get.handler.HandlerGetTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.get.structures.RequestGetTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.get.structures.ResponseGetTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.post.handler.HandlerPostTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.post.structures.RequestPostTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.post.structures.ResponsePostTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.put.handler.HandlerPutTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.put.structures.RequestPutTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.put.structures.ResponsePutTaskChecklistItem;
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
 * Description: Controller for task checklist item API endpoints.
 */

@RestController
public class TaskChecklistItemController {

    private final HandlerGetTaskChecklistItem handlerGetTaskChecklistItem;
    private final HandlerPostTaskChecklistItem handlerPostTaskChecklistItem;
    private final HandlerPutTaskChecklistItem handlerPutTaskChecklistItem;
    private final HandlerDeleteTaskChecklistItem handlerDeleteTaskChecklistItem;

    public TaskChecklistItemController(
        HandlerGetTaskChecklistItem handlerGetTaskChecklistItem,
        HandlerPostTaskChecklistItem handlerPostTaskChecklistItem,
        HandlerPutTaskChecklistItem handlerPutTaskChecklistItem,
        HandlerDeleteTaskChecklistItem handlerDeleteTaskChecklistItem
    ) {
        this.handlerGetTaskChecklistItem = handlerGetTaskChecklistItem;
        this.handlerPostTaskChecklistItem = handlerPostTaskChecklistItem;
        this.handlerPutTaskChecklistItem = handlerPutTaskChecklistItem;
        this.handlerDeleteTaskChecklistItem = handlerDeleteTaskChecklistItem;
    }

    /**
     * Web Service Get Task Checklist Item
     */

    @GetMapping(EnumTypeEndpoint.GET_TASK_CHECKLIST_ITEM)
    public BaseResponse<List<ResponseGetTaskChecklistItem>> getTaskChecklistItem(
        @RequestBody(required = false) RequestGetTaskChecklistItem request,
        HttpServletRequest httpRequest,
        @RequestAttribute("user") User currentUser
    ) {
        request = RequestQueryBinder.resolve(RequestGetTaskChecklistItem.class, httpRequest, request);
        request.validate();
        Page<ResponseGetTaskChecklistItem> response = handlerGetTaskChecklistItem.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post Task Checklist Item
     */

    @PostMapping(EnumTypeEndpoint.POST_TASK_CHECKLIST_ITEM)
    public BaseResponse<List<ResponsePostTaskChecklistItem>> postTaskChecklistItem(
        @RequestBody(required = true) RequestPostTaskChecklistItem request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePostTaskChecklistItem response = handlerPostTaskChecklistItem.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Put Task Checklist Item
     */

    @PutMapping(EnumTypeEndpoint.PUT_TASK_CHECKLIST_ITEM)
    public BaseResponse<List<ResponsePutTaskChecklistItem>> putTaskChecklistItem(
        @RequestBody(required = true) RequestPutTaskChecklistItem request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePutTaskChecklistItem response = handlerPutTaskChecklistItem.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete Task Checklist Item
     */

    @DeleteMapping(EnumTypeEndpoint.DELETE_TASK_CHECKLIST_ITEM)
    public BaseResponse<List<ResponseDeleteTaskChecklistItem>> deleteTaskChecklistItem(
        @RequestBody(required = true) RequestDeleteTaskChecklistItem request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteTaskChecklistItem response = handlerDeleteTaskChecklistItem.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
