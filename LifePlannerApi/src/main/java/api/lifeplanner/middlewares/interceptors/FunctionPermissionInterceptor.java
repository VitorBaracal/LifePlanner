package api.lifeplanner.middlewares.interceptors;

import api.lifeplanner.middlewares.security.FunctionPermissionService;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.functions.core.FunctionCatalogReader;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Description: Enforces function grants for catalog-gated endpoints ({@code URI → code → UserFunction}), with ADMIN bypass.
 */

@Component
public class FunctionPermissionInterceptor implements HandlerInterceptor {

    private final FunctionPermissionService functionPermissionService;

    public FunctionPermissionInterceptor(FunctionPermissionService functionPermissionService) {
        this.functionPermissionService = functionPermissionService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {

        if (isPublicPath(request.getRequestURI())) {
            return true;
        }

        User user = (User) request.getAttribute("user");
        if (user == null) {
            return true;
        }

        String functionCode = FunctionCatalogReader.codeFromRequestUri(request.getRequestURI());
        if (functionCode == null) {
            return true;
        }

        functionPermissionService.assertAccess(user, functionCode);
        return true;
    }

    private static boolean isPublicPath(String requestUri) {
        return EnumTypeEndpoint.AUTH.equals(requestUri)
            || EnumTypeEndpoint.POST_USER.equals(requestUri);
    }
}
