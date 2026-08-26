package api.lifeplanner.modules.endpoints.usr.userFunction.post.structures;

import api.lifeplanner.models.entities.modules.usr.UserFunction;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.shared.enums.modules.sys.EnumModules;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Description: HTTP response DTO for POST UserFunction (Usr). Result payload for the UserFunction create operation.
 */

@JsonPropertyOrder({ "id", "user", "function", "functionCode", "functionName", "httpMethod", "entity", "module", "createdAt" })
public class ResponsePostUserFunction {

    private final Long id;
    private final Long user;
    private final Long function;
    private final String functionCode;
    private final String functionName;
    private final EnumHttpMethod httpMethod;
    private final EnumEntity entity;
    private final EnumModules module;
    private final LocalDateTime createdAt;

    public ResponsePostUserFunction(UserFunction userFunction) {
        this.id = userFunction.getId();
        this.user = userFunction.getUser().getId();
        this.function = userFunction.getFunction().getId();
        this.functionCode = userFunction.getFunction().getCode();
        this.functionName = userFunction.getFunction().getName();
        this.httpMethod = userFunction.getFunction().getHttpMethod();
        this.entity = userFunction.getFunction().getEntity();
        this.module = userFunction.getFunction().getModule();
        this.createdAt = userFunction.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getUser() {
        return user;
    }

    public Long getFunction() {
        return function;
    }

    public String getFunctionCode() {
        return functionCode;
    }

    public String getFunctionName() {
        return functionName;
    }

    public EnumHttpMethod getHttpMethod() {
        return httpMethod;
    }

    public EnumEntity getEntity() {
        return entity;
    }

    public EnumModules getModule() {
        return module;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
