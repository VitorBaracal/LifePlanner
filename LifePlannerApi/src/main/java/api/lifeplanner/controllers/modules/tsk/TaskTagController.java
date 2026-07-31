package api.lifeplanner.controllers.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.services.tsk.tasktag.webServicePostTaskTag.handler.HandlerPostTaskTag;
import api.lifeplanner.services.tsk.tasktag.webServicePostTaskTag.structures.RequestPostTaskTag;
import api.lifeplanner.services.tsk.tasktag.webServicePostTaskTag.structures.ResponsePostTaskTag;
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

    public TaskTagController(HandlerPostTaskTag handlerPostTaskTag) {
        this.handlerPostTaskTag = handlerPostTaskTag;
    }

    /**
     * Web Service Post Task Tag
     */

    @PostMapping(EnumTypeEndpoint.WEB_SERVICE_POST_TASK_TAG)
    public BaseResponse<List<ResponsePostTaskTag>> postTaskTag(
        @RequestBody(required = true) RequestPostTaskTag request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePostTaskTag response = handlerPostTaskTag.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
