package api.lifeplanner.controllers.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import api.lifeplanner.modules.endpoints.tsk.task.delete.handler.HandlerDeleteTask;
import api.lifeplanner.modules.endpoints.tsk.task.finish.handler.HandlerFinishTask;
import api.lifeplanner.modules.endpoints.tsk.task.finish.structures.RequestFinishTask;
import api.lifeplanner.modules.endpoints.tsk.task.finish.structures.ResponseFinishTask;
import api.lifeplanner.modules.endpoints.tsk.task.delete.structures.RequestDeleteTask;
import api.lifeplanner.modules.endpoints.tsk.task.delete.structures.ResponseDeleteTask;
import api.lifeplanner.modules.endpoints.tsk.task.get.handler.HandlerGetTask;
import api.lifeplanner.modules.endpoints.tsk.task.get.structures.RequestGetTask;
import api.lifeplanner.modules.endpoints.tsk.task.get.structures.ResponseGetTask;
import api.lifeplanner.modules.endpoints.tsk.task.post.handler.HandlerPostTask;
import api.lifeplanner.modules.endpoints.tsk.task.post.structures.RequestPostTask;
import api.lifeplanner.modules.endpoints.tsk.task.post.structures.ResponsePostTask;
import api.lifeplanner.modules.endpoints.tsk.task.put.handler.HandlerPutTask;
import api.lifeplanner.modules.endpoints.tsk.task.put.structures.RequestPutTask;
import api.lifeplanner.modules.endpoints.tsk.task.put.structures.ResponsePutTask;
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
 * Author: Vitor GuimarÃ£es TI
 * Description: Controller for task resource API endpoints.
 */

@RestController
public class TaskController {

    private final HandlerGetTask handlerGetTask;
    private final HandlerPostTask handlerPostTask;
    private final HandlerPutTask handlerPutTask;
    private final HandlerDeleteTask handlerDeleteTask;
    private final HandlerFinishTask handlerFinishTask;

    public TaskController(
        HandlerGetTask handlerGetTask,
        HandlerPostTask handlerPostTask,
        HandlerPutTask handlerPutTask,
        HandlerDeleteTask handlerDeleteTask,
        HandlerFinishTask handlerFinishTask
    ) {
        this.handlerGetTask = handlerGetTask;
        this.handlerPostTask = handlerPostTask;
        this.handlerPutTask = handlerPutTask;
        this.handlerDeleteTask = handlerDeleteTask;
        this.handlerFinishTask = handlerFinishTask;
    }

    /**
     * Web Service Get Task
     */

    @GetMapping(EnumTypeEndpoint.GET_TASK)
    public BaseResponse<List<ResponseGetTask>> getTask(
        @RequestBody(required = false) RequestGetTask request,
        HttpServletRequest httpRequest,
        @RequestAttribute("user") User currentUser
    ) {
        request = RequestQueryBinder.resolve(RequestGetTask.class, httpRequest, request);
        request.validate();
        Page<ResponseGetTask> response = handlerGetTask.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }

    /**
     * Web Service Post Task
     */

    @PostMapping(EnumTypeEndpoint.POST_TASK)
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

    @PutMapping(EnumTypeEndpoint.PUT_TASK)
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

    @DeleteMapping(EnumTypeEndpoint.DELETE_TASK)
    public BaseResponse<List<ResponseDeleteTask>> deleteTask(
        @RequestBody(required = true) RequestDeleteTask request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteTask response = handlerDeleteTask.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Finish Task
     */

    @PostMapping(EnumTypeEndpoint.FINISH_TASK)
    public BaseResponse<List<ResponseFinishTask>> finishTask(
        @RequestBody(required = true) RequestFinishTask request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseFinishTask response = handlerFinishTask.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
