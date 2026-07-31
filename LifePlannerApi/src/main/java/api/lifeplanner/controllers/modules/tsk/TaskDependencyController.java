package api.lifeplanner.controllers.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.models.structures.filters.RequestQueryBinder;
import api.lifeplanner.services.tsk.taskdependency.webServiceDeleteTaskDependency.handler.HandlerDeleteTaskDependency;
import api.lifeplanner.services.tsk.taskdependency.webServiceDeleteTaskDependency.structures.RequestDeleteTaskDependency;
import api.lifeplanner.services.tsk.taskdependency.webServiceDeleteTaskDependency.structures.ResponseDeleteTaskDependency;
import api.lifeplanner.services.tsk.taskdependency.webServiceGetTaskDependency.handler.HandlerGetTaskDependency;
import api.lifeplanner.services.tsk.taskdependency.webServiceGetTaskDependency.structures.RequestGetTaskDependency;
import api.lifeplanner.services.tsk.taskdependency.webServiceGetTaskDependency.structures.ResponseGetTaskDependency;
import api.lifeplanner.services.tsk.taskdependency.webServicePostTaskDependency.handler.HandlerPostTaskDependency;
import api.lifeplanner.services.tsk.taskdependency.webServicePostTaskDependency.structures.RequestPostTaskDependency;
import api.lifeplanner.services.tsk.taskdependency.webServicePostTaskDependency.structures.ResponsePostTaskDependency;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for task dependency API endpoints.
 */

@RestController
public class TaskDependencyController {

    private final HandlerGetTaskDependency handlerGetTaskDependency;
    private final HandlerPostTaskDependency handlerPostTaskDependency;
    private final HandlerDeleteTaskDependency handlerDeleteTaskDependency;

    public TaskDependencyController(
        HandlerGetTaskDependency handlerGetTaskDependency,
        HandlerPostTaskDependency handlerPostTaskDependency,
        HandlerDeleteTaskDependency handlerDeleteTaskDependency
    ) {
        this.handlerGetTaskDependency = handlerGetTaskDependency;
        this.handlerPostTaskDependency = handlerPostTaskDependency;
        this.handlerDeleteTaskDependency = handlerDeleteTaskDependency;
    }

    /**
     * Web Service Get Task Dependency
     */

    @GetMapping(EnumTypeEndpoint.WEB_SERVICE_GET_TASK_DEPENDENCY)
    public BaseResponse<List<ResponseGetTaskDependency>> getTaskDependency(
        @RequestBody(required = false) RequestGetTaskDependency request,
        HttpServletRequest httpRequest,
        @RequestAttribute("user") User currentUser
    ) {
        if (request == null) {
            request = RequestQueryBinder.fromQuery(RequestGetTaskDependency.class, httpRequest);
        }
        request.validate();
        Page<ResponseGetTaskDependency> response = handlerGetTaskDependency.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post Task Dependency
     */

    @PostMapping(EnumTypeEndpoint.WEB_SERVICE_POST_TASK_DEPENDENCY)
    public BaseResponse<List<ResponsePostTaskDependency>> postTaskDependency(
        @RequestBody(required = true) RequestPostTaskDependency request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePostTaskDependency response = handlerPostTaskDependency.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete Task Dependency
     */

    @DeleteMapping(EnumTypeEndpoint.WEB_SERVICE_DELETE_TASK_DEPENDENCY)
    public BaseResponse<List<ResponseDeleteTaskDependency>> deleteTaskDependency(
        @RequestBody(required = true) RequestDeleteTaskDependency request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteTaskDependency response = handlerDeleteTaskDependency.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
