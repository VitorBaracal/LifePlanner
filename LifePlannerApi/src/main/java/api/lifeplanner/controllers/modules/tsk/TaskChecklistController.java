package api.lifeplanner.controllers.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import api.lifeplanner.services.core.tsk.taskChecklist.get.handler.HandlerGetTaskChecklist;
import api.lifeplanner.services.core.tsk.taskChecklist.get.structures.RequestGetTaskChecklist;
import api.lifeplanner.services.core.tsk.taskChecklist.get.structures.ResponseGetTaskChecklist;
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
 * Description: Controller for task checklist API endpoints.
 */

@RestController
public class TaskChecklistController {

    private final HandlerGetTaskChecklist handlerGetTaskChecklist;

    public TaskChecklistController(HandlerGetTaskChecklist handlerGetTaskChecklist) {
        this.handlerGetTaskChecklist = handlerGetTaskChecklist;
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
}
