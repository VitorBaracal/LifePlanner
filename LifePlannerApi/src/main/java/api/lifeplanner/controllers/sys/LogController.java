package api.lifeplanner.controllers.sys;

import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.filters.RequestQueryBinder;
import api.lifeplanner.modules.endpoints.sys.log.get.handler.HandlerGetLog;
import api.lifeplanner.modules.endpoints.sys.log.get.structures.RequestGetLog;
import api.lifeplanner.modules.endpoints.sys.log.get.structures.ResponseGetLog;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Created at: 04/04/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for log resource API endpoints.
 */

@RestController
public class LogController {

    private final HandlerGetLog handlerGetLog;

    public LogController(HandlerGetLog handlerGetLog) {
        this.handlerGetLog = handlerGetLog;
    }

    /**
     * Web Service Get Log
     */

    @GetMapping(EnumTypeEndpoint.GET_LOG)
    public BaseResponse<List<ResponseGetLog>> getLog(
        @RequestBody(required = false) RequestGetLog request,
        HttpServletRequest httpRequest
    ) {

        request = RequestQueryBinder.resolve(RequestGetLog.class, httpRequest, request);
        request.validate();
        Page<ResponseGetLog> response = handlerGetLog.execute(request);
        return BaseResponse.successPage(response);
    }
}
