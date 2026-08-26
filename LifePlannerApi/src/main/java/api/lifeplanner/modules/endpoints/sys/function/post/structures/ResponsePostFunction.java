package api.lifeplanner.modules.endpoints.sys.function.post.structures;

import api.lifeplanner.models.entities.modules.sys.Function;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.shared.enums.modules.sys.EnumModules;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Function
 * Description: HTTP response DTO for POST Function (Sys). Result payload for the function sync operation.
 */

@JsonPropertyOrder({ "id", "code", "name", "description", "httpMethod", "entity", "module", "createdAt", "updatedAt" })
public class ResponsePostFunction {

    private final Long id;
    private final String code;
    private final String name;
    private final String description;
    private final EnumHttpMethod httpMethod;
    private final EnumEntity entity;
    private final EnumModules module;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public ResponsePostFunction(Function function) {
        this.id = function.getId();
        this.code = function.getCode();
        this.name = function.getName();
        this.description = function.getDescription();
        this.httpMethod = function.getHttpMethod();
        this.entity = function.getEntity();
        this.module = function.getModule();
        this.createdAt = function.getCreatedAt();
        this.updatedAt = function.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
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

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
