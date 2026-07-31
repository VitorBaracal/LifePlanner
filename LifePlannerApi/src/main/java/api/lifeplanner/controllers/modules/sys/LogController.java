package api.lifeplanner.controllers.modules.sys;

import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.models.structures.filters.RequestQueryBinder;
import api.lifeplanner.services.sys.log.webServiceGetLog.handler.HandlerGetLog;
import api.lifeplanner.services.sys.log.webServiceGetLog.structures.RequestGetLog;
import api.lifeplanner.services.sys.log.webServiceGetLog.structures.ResponseGetLog;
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

    @GetMapping(EnumTypeEndpoint.WEB_SERVICE_GET_LOG)
    public BaseResponse<List<ResponseGetLog>> getLog(
        @RequestBody(required = false) RequestGetLog request,
        HttpServletRequest httpRequest
    ) {

        if (request == null) {
            request = RequestQueryBinder.fromQuery(RequestGetLog.class, httpRequest);
        }

        request.validate();
        Page<ResponseGetLog> response = handlerGetLog.execute(request);
        return BaseResponse.successPage(response);
    }
}
