package api.lifeplanner.controllers.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.services.tsk.task.webServiceGetTask.handler.HandlerGetTask;
import api.lifeplanner.services.tsk.task.webServiceGetTask.structures.RequestGetTask;
import api.lifeplanner.services.tsk.task.webServiceGetTask.structures.ResponseGetTask;
import api.lifeplanner.services.tsk.task.webServicePostTask.handler.HandlerPostTask;
import api.lifeplanner.services.tsk.task.webServicePostTask.structures.RequestPostTask;
import api.lifeplanner.services.tsk.task.webServicePostTask.structures.ResponsePostTask;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
    private final HandlerPostTask handlerPostTask;

    public TaskController(HandlerGetTask handlerGetTask, HandlerPostTask handlerPostTask) {
        this.handlerGetTask = handlerGetTask;
        this.handlerPostTask = handlerPostTask;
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

    /**
     * Web Service Post Task
     */

    @PostMapping(EnumTypeEndpoint.WEB_SERVICE_POST_TASK)
    public BaseResponse<List<ResponsePostTask>> postTask(
        @RequestBody(required = true) RequestPostTask request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePostTask response = handlerPostTask.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
