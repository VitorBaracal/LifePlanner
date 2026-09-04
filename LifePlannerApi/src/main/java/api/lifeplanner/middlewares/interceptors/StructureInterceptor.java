package api.lifeplanner.middlewares.interceptors;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.modules.usr.EnumUserRole;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.shared.structures.field.StructureBuilder;
import api.lifeplanner.shared.structures.filters.BaseFilters;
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
 * Description: Interceptor that detects {@code ?structure=true} in the request URL and returns the standardized field structure instead of invoking the controller. GET list DTOs extending {@link BaseFilters} include {@code dateFilters}; POST, PUT and DELETE return {@code entityFilters} only. Fields respect {@link api.lifeplanner.shared.enums.api.EnumFieldVisibility} for the authenticated caller.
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

        if (handlerMethod.getMethodParameters().length == 0) {
            return true;
        }

        Class<?> requestClass = handlerMethod.getMethodParameters()[0].getParameterType();

        EnumUserRole viewerRole = resolveViewerRole(request);
        StructureBuilder.GroupedStructure grouped = StructureBuilder.buildGrouped(requestClass, viewerRole);

        BaseResponse<Map<String, Object>> apiResponse = BaseFilters.class.isAssignableFrom(requestClass)
            ? BaseResponse.successGroupedFilters(grouped.entityFilters(), grouped.dateFilters())
            : BaseResponse.successEntityFilters(grouped.entityFilters());

        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("application/json");

        response.getWriter().write(objectMapper.writeValueAsString(apiResponse));

        return false;
    }

    private static EnumUserRole resolveViewerRole(HttpServletRequest request) {
        Object userAttribute = request.getAttribute("user");
        if (userAttribute instanceof User user) {
            return user.getRole();
        }
        return null;
    }
}
