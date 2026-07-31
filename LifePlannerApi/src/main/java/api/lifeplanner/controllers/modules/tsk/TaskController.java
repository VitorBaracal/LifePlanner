package api.lifeplanner.controllers.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.models.structures.filters.RequestQueryBinder;
import api.lifeplanner.services.tsk.task.webServiceDeleteTask.handler.HandlerDeleteTask;
import api.lifeplanner.services.tsk.task.webServiceDeleteTask.structures.RequestDeleteTask;
import api.lifeplanner.services.tsk.task.webServiceDeleteTask.structures.ResponseDeleteTask;
import api.lifeplanner.services.tsk.task.webServiceGetTask.handler.HandlerGetTask;
import api.lifeplanner.services.tsk.task.webServiceGetTask.structures.RequestGetTask;
import api.lifeplanner.services.tsk.task.webServiceGetTask.structures.ResponseGetTask;
import api.lifeplanner.services.tsk.task.webServicePostTask.handler.HandlerPostTask;
import api.lifeplanner.services.tsk.task.webServicePostTask.structures.RequestPostTask;
import api.lifeplanner.services.tsk.task.webServicePostTask.structures.ResponsePostTask;
import api.lifeplanner.services.tsk.task.webServicePutTask.handler.HandlerPutTask;
import api.lifeplanner.services.tsk.task.webServicePutTask.structures.RequestPutTask;
import api.lifeplanner.services.tsk.task.webServicePutTask.structures.ResponsePutTask;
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
 * Created at: 05/05/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for task resource API endpoints.
 */

@RestController
public class TaskController {

    private final HandlerGetTask handlerGetTask;
    private final HandlerPostTask handlerPostTask;
    private final HandlerPutTask handlerPutTask;
    private final HandlerDeleteTask handlerDeleteTask;

    public TaskController(
        HandlerGetTask handlerGetTask,
        HandlerPostTask handlerPostTask,
        HandlerPutTask handlerPutTask,
        HandlerDeleteTask handlerDeleteTask
    ) {
        this.handlerGetTask = handlerGetTask;
        this.handlerPostTask = handlerPostTask;
        this.handlerPutTask = handlerPutTask;
        this.handlerDeleteTask = handlerDeleteTask;
    }

    /**
     * Web Service Get Task
     */

    @GetMapping(EnumTypeEndpoint.WEB_SERVICE_GET_TASK)
    public BaseResponse<List<ResponseGetTask>> getTask(
        @RequestBody(required = false) RequestGetTask request,
        HttpServletRequest httpRequest,
        @RequestAttribute("user") User currentUser
    ) {
        if (request == null) {
            request = RequestQueryBinder.fromQuery(RequestGetTask.class, httpRequest);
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

    /**
     * Web Service Put Task
     */

    @PutMapping(EnumTypeEndpoint.WEB_SERVICE_PUT_TASK)
    public BaseResponse<List<ResponsePutTask>> putTask(
        @RequestBody(required = true) RequestPutTask request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePutTask response = handlerPutTask.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete Task
     */

    @DeleteMapping(EnumTypeEndpoint.WEB_SERVICE_DELETE_TASK)
    public BaseResponse<List<ResponseDeleteTask>> deleteTask(
        @RequestBody(required = true) RequestDeleteTask request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteTask response = handlerDeleteTask.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
