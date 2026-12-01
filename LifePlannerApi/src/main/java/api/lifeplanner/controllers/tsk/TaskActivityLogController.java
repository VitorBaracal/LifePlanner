package api.lifeplanner.controllers.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.taskActivityLog.get.handler.HandlerGetTaskActivityLog;
import api.lifeplanner.modules.endpoints.tsk.taskActivityLog.get.structures.RequestGetTaskActivityLog;
import api.lifeplanner.modules.endpoints.tsk.taskActivityLog.get.structures.ResponseGetTaskActivityLog;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created at: 22/11/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for task activity log API endpoints (read-only timeline).
 */

@RestController
public class TaskActivityLogController {

    private final HandlerGetTaskActivityLog handlerGetTaskActivityLog;

    public TaskActivityLogController(HandlerGetTaskActivityLog handlerGetTaskActivityLog) {
        this.handlerGetTaskActivityLog = handlerGetTaskActivityLog;
    }

    /**
     * Web Service Get Task Activity Log
     */

    @GetMapping(EnumTypeEndpoint.GET_TASK_ACTIVITY_LOG)
    public BaseResponse<List<ResponseGetTaskActivityLog>> getTaskActivityLog(
        @RequestBody(required = false) RequestGetTaskActivityLog request,
        HttpServletRequest httpRequest,
        @RequestAttribute("user") User currentUser
    ) {
        request = RequestQueryBinder.resolve(RequestGetTaskActivityLog.class, httpRequest, request);
        request.validate();
        Page<ResponseGetTaskActivityLog> response = handlerGetTaskActivityLog.execute(request, currentUser);
        return BaseResponse.successPage(response);
    }
}
