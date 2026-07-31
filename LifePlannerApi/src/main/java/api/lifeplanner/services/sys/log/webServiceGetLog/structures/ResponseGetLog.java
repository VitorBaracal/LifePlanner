package api.lifeplanner.services.sys.log.webServiceGetLog.structures;

import api.lifeplanner.models.entities.modules.sys.Log;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 04/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Log
 * Description: HTTP response DTO for GET Log (Sys). Projected field set for a single Log row.
 */

@JsonPropertyOrder({
    "id", "endpoint", "method", "statusCode", "status", "durationMs",
    "relatedId", "userId", "apikeyPrefix", "ip", "errorCode", "createdAt"
})
public class ResponseGetLog {

    private final Long id;
    private final String endpoint;
    private final String method;
    private final Integer statusCode;
    private final String status;
    private final Long durationMs;
    private final Long relatedId;
    private final Long userId;
    private final String apikeyPrefix;
    private final String ip;
    private final String errorCode;
    private final LocalDateTime createdAt;

    public ResponseGetLog(Log log) {
        this.id = log.getId();
        this.endpoint = log.getEndpoint();
        this.method = log.getHttpMethod().toString();
        this.statusCode = log.getStatusCode();
        this.status = log.getStatus().toString();
        this.durationMs = log.getDurationMs();
        this.relatedId = log.getRelatedId();
        this.userId = log.getUser() != null ? log.getUser().getId() : null;
        this.apikeyPrefix = log.getApikeyPrefix();
        this.ip = log.getIpAddress();
        this.errorCode = log.getErrorCode();
        this.createdAt = log.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public String getMethod() {
        return method;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public String getStatus() {
        return status;
    }

    public Long getDurationMs() {
        return durationMs;
    }

    public Long getRelatedId() {
        return relatedId;
    }

    public Long getUserId() {
        return userId;
    }

    public String getApikeyPrefix() {
        return apikeyPrefix;
    }

    public String getIp() {
        return ip;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
