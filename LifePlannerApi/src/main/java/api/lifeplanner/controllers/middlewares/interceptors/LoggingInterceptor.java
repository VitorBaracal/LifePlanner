package api.lifeplanner.controllers.middlewares.interceptors;

import api.lifeplanner.models.entities.modules.sys.Log;
import api.lifeplanner.models.structures.logs.LogService;
import api.lifeplanner.models.structures.logs.StructureLogBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Created at: 27/03/2026
 * Author: Vitor Guimarães TI
 * Description: Intercepts HTTP requests to generate and persist log records.
 */

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    private static final String START_TIME = "startTime";

    private final LogService logService;

    public LoggingInterceptor(LogService logService) {
        this.logService = logService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute(START_TIME, System.currentTimeMillis());
        return true;
    }

    @Override
    public void afterCompletion(
        HttpServletRequest request,
        HttpServletResponse response,
        Object handler,
        Exception exception
    ) {
        Log log = StructureLogBuilder.build(request, response);
        logService.save(log);
    }
}
