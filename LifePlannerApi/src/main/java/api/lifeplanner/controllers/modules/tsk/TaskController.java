package api.lifeplanner.controllers.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.services.tsk.task.webServiceGetTask.handler.HandlerGetTask;
import api.lifeplanner.services.tsk.task.webServiceGetTask.structures.RequestGetTask;
import api.lifeplanner.services.tsk.task.webServiceGetTask.structures.ResponseGetTask;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created at: 05/05/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for task resource API endpoints.
 */

@RestController
public class TaskController {

    private final HandlerGetTask handlerGetTask;

    public TaskController(HandlerGetTask handlerGetTask) {
        this.handlerGetTask = handlerGetTask;
    }

    /**
     * Web Service Get Task
     */

    @GetMapping(EnumTypeEndpoint.WEB_SERVICE_GET_TASK)
    public BaseResponse<List<ResponseGetTask>> getTask(
        @RequestBody(required = false) RequestGetTask request,
        @RequestAttribute("user") User currentUser
    ) {
        if (request == null) {
            request = new RequestGetTask();
        }
        request.validate();
        Page<ResponseGetTask> response = handlerGetTask.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }
}
