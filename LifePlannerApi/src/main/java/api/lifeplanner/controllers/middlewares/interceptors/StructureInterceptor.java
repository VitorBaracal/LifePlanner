package api.lifeplanner.controllers.middlewares.interceptors;

import api.lifeplanner.models.structures.base.BaseRequest;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.models.structures.field.StructureBuilder;
import api.lifeplanner.models.structures.filters.BaseFilters;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

/**
 * Created at: 09/03/2026
 * Author: Vitor Guimarães TI
 * Description: Interceptor that detects {@code ?structure=true} in the request URL and returns the standardized field structure instead of invoking the controller. GET list DTOs extending {@link BaseFilters} include {@code dateFilters}; POST, PUT and DELETE return {@code entityFilters} only.
 */

@Component
public class StructureInterceptor implements HandlerInterceptor {

    private final ObjectMapper objectMapper;

    public StructureInterceptor(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String structureQueryParam = request.getParameter("structure");

        if (!"true".equalsIgnoreCase(structureQueryParam)) {
            return true;
        }

        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return true;
        }

        Class<?> requestClass = null;
        for (var parameter : handlerMethod.getMethodParameters()) {
            if (BaseRequest.class.isAssignableFrom(parameter.getParameterType())) {
                requestClass = parameter.getParameterType();
                break;
            }
        }
        if (requestClass == null) {
            return true;
        }

        StructureBuilder.GroupedStructure grouped = StructureBuilder.buildGrouped(requestClass);

        BaseResponse<Map<String, Object>> apiResponse = BaseFilters.class.isAssignableFrom(requestClass)
            ? BaseResponse.successGroupedFilters(grouped.entityFilters(), grouped.dateFilters())
            : BaseResponse.successEntityFilters(grouped.entityFilters());

        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("application/json");

        response.getWriter().write(objectMapper.writeValueAsString(apiResponse));

        return false;
    }
}