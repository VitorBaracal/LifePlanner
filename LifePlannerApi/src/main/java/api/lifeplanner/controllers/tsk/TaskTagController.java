package api.lifeplanner.controllers.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.modules.endpoints.tsk.taskTag.delete.handler.HandlerDeleteTaskTag;
import api.lifeplanner.modules.endpoints.tsk.taskTag.delete.structures.RequestDeleteTaskTag;
import api.lifeplanner.modules.endpoints.tsk.taskTag.delete.structures.ResponseDeleteTaskTag;
import api.lifeplanner.modules.endpoints.tsk.taskTag.post.handler.HandlerPostTaskTag;
import api.lifeplanner.modules.endpoints.tsk.taskTag.post.structures.RequestPostTaskTag;
import api.lifeplanner.modules.endpoints.tsk.taskTag.post.structures.ResponsePostTaskTag;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for task-tag relationship API endpoints.
 */

@RestController
public class TaskTagController {

    private final HandlerPostTaskTag handlerPostTaskTag;
    private final HandlerDeleteTaskTag handlerDeleteTaskTag;

    public TaskTagController(HandlerPostTaskTag handlerPostTaskTag, HandlerDeleteTaskTag handlerDeleteTaskTag) {
        this.handlerPostTaskTag = handlerPostTaskTag;
        this.handlerDeleteTaskTag = handlerDeleteTaskTag;
    }

    /**
     * Web Service Post Task Tag
     */

    @PostMapping(EnumTypeEndpoint.POST_TASK_TAG)
    public BaseResponse<List<ResponsePostTaskTag>> postTaskTag(
        @RequestBody(required = true) RequestPostTaskTag request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePostTaskTag response = handlerPostTaskTag.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete Task Tag
     */

    @DeleteMapping(EnumTypeEndpoint.DELETE_TASK_TAG)
    public BaseResponse<List<ResponseDeleteTaskTag>> deleteTaskTag(
        @RequestBody(required = true) RequestDeleteTaskTag request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteTaskTag response = handlerDeleteTaskTag.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
