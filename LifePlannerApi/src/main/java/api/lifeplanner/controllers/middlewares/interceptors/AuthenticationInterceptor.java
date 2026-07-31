package api.lifeplanner.controllers.middlewares.interceptors;

import api.lifeplanner.controllers.middlewares.security.JwtService;
import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.models.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.models.exceptions.types.FailureException;
import api.lifeplanner.models.exceptions.types.OperationException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Description: Authenticates requests via {@code Authorization: Bearer <jwt>} or header {@code api}. Sets {@code request} attribute {@code user} for downstream controllers.
 */

@Component
public class AuthenticationInterceptor implements HandlerInterceptor {

    private static final String APPLICATION_JSON = "application/json";

    private final JwtService jwtService;
    private final UserDao userDao;

    public AuthenticationInterceptor(JwtService jwtService, UserDao userDao) {
        this.jwtService = jwtService;
        this.userDao = userDao;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {

        assertJsonContentType(request);

        if (isPublicPath(request.getRequestURI())) {
            return true;
        }

        String authorization = request.getHeader(JwtService.AUTHORIZATION_HEADER);
        if (authorization != null && !authorization.isBlank()) {
            String rawJwt = jwtService.extractBearerToken(authorization);
            Long userId = jwtService.parseAndValidate(rawJwt);
            User user = userDao.findById(userId)
                .filter(u -> u.getStatus() == EnumUserStatus.ACTIVE)
                .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00004));
            request.setAttribute("user", user);
            return true;
        }

        String apiKey = request.getHeader("api");
        if (apiKey != null && !apiKey.isBlank()) {
            var userExists = userDao.findByApiKeyAndStatus(apiKey, EnumUserStatus.ACTIVE);
            if (userExists.isEmpty()) {
                throw new OperationException(EnumMessageOperation.OEX00001);
            }
            request.setAttribute("user", userExists.get());
            return true;
        }

        throw new FailureException(EnumMessageFailure.FEX00010);
    }

    private static boolean isPublicPath(String requestUri) {
        return EnumTypeEndpoint.WEB_SERVICE_POST_AUTH.equals(requestUri)
            || EnumTypeEndpoint.WEB_SERVICE_POST_USER.equals(requestUri);
    }

    private static void assertJsonContentType(HttpServletRequest request) {
        String contentType = request.getHeader("Content-Type");
        if (contentType == null || contentType.isBlank()) {
            if (EnumHttpMethod.GET.name().equalsIgnoreCase(request.getMethod())) {
                return;
            }
            throw new FailureException(EnumMessageFailure.FEX00002);
        }
        if (!contentType.toLowerCase().contains(APPLICATION_JSON)) {
            throw new FailureException(EnumMessageFailure.FEX00003);
        }
    }
}
