package api.lifeplanner.controllers.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import api.lifeplanner.services.core.tsk.taskChecklistItem.get.handler.HandlerGetTaskChecklistItem;
import api.lifeplanner.services.core.tsk.taskChecklistItem.get.structures.RequestGetTaskChecklistItem;
import api.lifeplanner.services.core.tsk.taskChecklistItem.get.structures.ResponseGetTaskChecklistItem;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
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

    public TaskChecklistItemController(HandlerGetTaskChecklistItem handlerGetTaskChecklistItem) {
        this.handlerGetTaskChecklistItem = handlerGetTaskChecklistItem;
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
}
