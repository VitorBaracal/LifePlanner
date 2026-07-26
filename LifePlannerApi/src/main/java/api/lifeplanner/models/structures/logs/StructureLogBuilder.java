package api.lifeplanner.models.structures.logs;

import api.lifeplanner.models.entities.modules.sys.Log;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.models.enums.modules.sys.EnumLogStatus;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Created at: 27/03/2026
 * Author: Vitor Guimarães TI
 * Description: Builds log objects from HTTP request and response data.
 */

public final class StructureLogBuilder {

    private static final String START_TIME = "startTime";

    private StructureLogBuilder() { }

    public static Log build(HttpServletRequest request, HttpServletResponse response) {

        Log log = new Log();

        setDuration(log, request);
        setRequestInfo(log, request);
        setStatusInfo(log, request, response);
        setRelatedId(log, request);
        setUserInfo(log, request);
        setIpAddress(log, request);

        return log;
    }

    /**
     * Sets the duration time of the request.
     */
    private static void setDuration(Log log, HttpServletRequest request) {
        Long startTime = (Long) request.getAttribute(START_TIME);
        log.setDurationMs(startTime != null ? System.currentTimeMillis() - startTime : 0L);
    }

    /**
     * Sets endpoint and HTTP method information.
     */
    private static void setRequestInfo(Log log, HttpServletRequest request) {
        log.setEndpoint(request.getRequestURI());
        log.setHttpMethod(EnumHttpMethod.valueOf(request.getMethod()));
    }

    /**
     * Sets status, status code and error code based on response.
     */
    private static void setStatusInfo(Log log, HttpServletRequest request, HttpServletResponse response) {

        int statusCode = response.getStatus();
        log.setStatusCode(statusCode);

        Object errorCodeObj = request.getAttribute("errorCode");

        if (statusCode >= 200 && statusCode < 300) {
            log.setStatus(EnumLogStatus.SUCCESS);
            log.setErrorCode(null);
        } else {
            log.setStatus(EnumLogStatus.ERROR);
            log.setErrorCode(errorCodeObj instanceof String ? (String) errorCodeObj : null);
        }
    }

    /**
     * Resolves and sets related entity id based on request and response.
     */
    private static void setRelatedId(Log log, HttpServletRequest request) {

        String method = request.getMethod();

        EnumHttpMethod httpMethod = EnumHttpMethod.valueOf(method);
        if (httpMethod == EnumHttpMethod.GET) {
            log.setRelatedId(null);
            return;
        }

        Long relatedId = null;

        Object relatedIdObj = request.getAttribute("relatedId");
        if (relatedIdObj instanceof Long idFromResponse) {
            relatedId = idFromResponse;
        }

        if (relatedId == null) {
            String idParam = request.getParameter("id");
            if (idParam != null) {
                try {
                    relatedId = Long.parseLong(idParam);
                } catch (NumberFormatException ignored) { }
            }
        }

        log.setRelatedId(relatedId);
    }

    /**
     * Sets user information and api key prefix if available.
     */
    private static void setUserInfo(Log log, HttpServletRequest request) {

        Object userObj = request.getAttribute("user");

        if (userObj instanceof User user) {
            log.setUserId(user.getId());

            if (user.getApiKey() != null && user.getApiKey().length() >= 8) {
                log.setApikeyPrefix(user.getApiKey().substring(0, 8));
            }
        }
    }

    /**
     * Resolves and sets client IP address.
     */
    private static void setIpAddress(Log log, HttpServletRequest request) {

        String ip = request.getHeader("X-Forwarded-For");

        if (ip != null && !ip.isBlank()) {
            ip = ip.split(",")[0].trim();
        } else {
            ip = request.getRemoteAddr();
        }

        log.setIpAddress(ip);
    }
}
