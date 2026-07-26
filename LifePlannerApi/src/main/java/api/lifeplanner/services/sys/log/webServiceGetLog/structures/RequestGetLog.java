package api.lifeplanner.services.sys.log.webServiceGetLog.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.models.enums.modules.sys.EnumLogStatus;
import api.lifeplanner.models.structures.filters.BaseFilters;

/**
 * Created at: 04/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Log
 * Description: HTTP request DTO for GET Log (Sys). Extends {@link BaseFilters}; carries optional filter fields and pagination for listing Log records.
 */

public class RequestGetLog extends BaseFilters {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by log id."
    )
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ENDPOINT,
        type = EnumTypeData.STRING,
        required = false,
        length = 255,
        description = "Optional filter by log endpoint."
    )
    private String endpoint;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.METHOD,
        type = EnumTypeData.ENUM,
        enumClass = EnumHttpMethod.class,
        required = false,
        length = 10,
        description = "Optional filter by log method."
    )
    private String method;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS_CODE,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 3,
        description = "Optional filter by log status code."
    )
    private Integer statusCode;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        enumClass = EnumLogStatus.class,
        required = false,
        length = 20,
        description = "Optional filter by log status."
    )
    private String status;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.DURATION,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 255,
        description = "Optional filter by log ms duration."
    )
    private Integer duration;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.RELATED_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by log related id."
    )
    private Long relatedId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by log user id."
    )
    private Long userId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.IP,
        type = EnumTypeData.STRING,
        required = false,
        length = 20,
        description = "Optional filter by log ip."
    )
    private String ip;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ERROR_CODE,
        type = EnumTypeData.STRING,
        required = false,
        length = 50,
        description = "Optional filter by log error code."
    )
    private String errorCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Long getRelatedId() {
        return relatedId;
    }

    public void setRelatedId(Long relatedId) {
        this.relatedId = relatedId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }
}
