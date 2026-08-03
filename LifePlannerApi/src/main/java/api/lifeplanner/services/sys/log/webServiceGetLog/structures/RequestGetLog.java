package api.lifeplanner.services.sys.log.webServiceGetLog.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.models.enums.modules.sys.EnumLogStatus;
import api.lifeplanner.models.structures.filters.BaseFilters;
import api.lifeplanner.models.structures.filters.MultiValue;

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
    private MultiValue<Long> id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ENDPOINT,
        type = EnumTypeData.STRING,
        required = false,
        length = 255,
        description = "Optional filter by log endpoint."
    )
    private MultiValue<String> endpoint;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.METHOD,
        type = EnumTypeData.ENUM,
        enumClass = EnumHttpMethod.class,
        required = false,
        length = 10,
        description = "Optional filter by log method."
    )
    private MultiValue<String> method;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS_CODE,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 3,
        description = "Optional filter by log status code."
    )
    private MultiValue<Integer> statusCode;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        enumClass = EnumLogStatus.class,
        required = false,
        length = 20,
        description = "Optional filter by log status."
    )
    private MultiValue<String> status;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.DURATION,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 255,
        description = "Optional filter by log ms duration."
    )
    private MultiValue<Integer> duration;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.RELATED_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by log related id."
    )
    private MultiValue<Long> relatedId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by log user id."
    )
    private MultiValue<Long> userId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.IP,
        type = EnumTypeData.STRING,
        required = false,
        length = 20,
        description = "Optional filter by log ip."
    )
    private MultiValue<String> ip;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ERROR_CODE,
        type = EnumTypeData.STRING,
        required = false,
        length = 50,
        description = "Optional filter by log error code."
    )
    private MultiValue<String> errorCode;

    public MultiValue<Long> getId() {
        return id;
    }

    public void setId(MultiValue<Long> id) {
        this.id = id;
    }

    public MultiValue<String> getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(MultiValue<String> endpoint) {
        this.endpoint = endpoint;
    }

    public MultiValue<String> getMethod() {
        return method;
    }

    public void setMethod(MultiValue<String> method) {
        this.method = method;
    }

    public MultiValue<Integer> getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(MultiValue<Integer> statusCode) {
        this.statusCode = statusCode;
    }

    public MultiValue<String> getStatus() {
        return status;
    }

    public void setStatus(MultiValue<String> status) {
        this.status = status;
    }

    public MultiValue<Integer> getDuration() {
        return duration;
    }

    public void setDuration(MultiValue<Integer> duration) {
        this.duration = duration;
    }

    public MultiValue<Long> getRelatedId() {
        return relatedId;
    }

    public void setRelatedId(MultiValue<Long> relatedId) {
        this.relatedId = relatedId;
    }

    public MultiValue<Long> getUserId() {
        return userId;
    }

    public void setUserId(MultiValue<Long> userId) {
        this.userId = userId;
    }

    public MultiValue<String> getIp() {
        return ip;
    }

    public void setIp(MultiValue<String> ip) {
        this.ip = ip;
    }

    public MultiValue<String> getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(MultiValue<String> errorCode) {
        this.errorCode = errorCode;
    }
}
