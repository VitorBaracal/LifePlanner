package api.lifeplanner.modules.endpoints.usr.userFunction.get.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.shared.enums.modules.sys.EnumModules;
import api.lifeplanner.shared.structures.filters.BaseFilters;
import api.lifeplanner.shared.structures.filters.MultiValue;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Description: HTTP request DTO for GET UserFunction (Usr). Extends {@link BaseFilters}; carries optional filter fields and pagination for listing UserFunction records.
 */

public class RequestGetUserFunction extends BaseFilters {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by user-function relationship id."
    )
    private MultiValue<Long> id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by user id."
    )
    private MultiValue<Long> user;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.FUNCTION,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by function id."
    )
    private MultiValue<Long> function;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CODE,
        type = EnumTypeData.STRING,
        required = false,
        length = 80,
        description = "Optional filter by function code (partial match, case-insensitive)."
    )
    private MultiValue<String> code;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 100,
        description = "Optional filter by function name (partial match, case-insensitive)."
    )
    private MultiValue<String> name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.METHOD,
        type = EnumTypeData.ENUM,
        enumClass = EnumHttpMethod.class,
        required = false,
        length = 10,
        description = "Optional filter by HTTP method."
    )
    private MultiValue<String> method;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ENTITY,
        type = EnumTypeData.ENUM,
        enumClass = EnumEntity.class,
        required = false,
        length = 40,
        description = "Optional filter by resource entity."
    )
    private MultiValue<String> entity;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.MODULE,
        type = EnumTypeData.ENUM,
        enumClass = EnumModules.class,
        required = false,
        length = 10,
        description = "Optional filter by product module."
    )
    private MultiValue<String> module;

    public MultiValue<Long> getId() {
        return id;
    }

    public void setId(MultiValue<Long> id) {
        this.id = id;
    }

    public MultiValue<Long> getUser() {
        return user;
    }

    public void setUser(MultiValue<Long> user) {
        this.user = user;
    }

    public MultiValue<Long> getFunction() {
        return function;
    }

    public void setFunction(MultiValue<Long> function) {
        this.function = function;
    }

    public MultiValue<String> getCode() {
        return code;
    }

    public void setCode(MultiValue<String> code) {
        this.code = code;
    }

    public MultiValue<String> getName() {
        return name;
    }

    public void setName(MultiValue<String> name) {
        this.name = name;
    }

    public MultiValue<String> getMethod() {
        return method;
    }

    public void setMethod(MultiValue<String> method) {
        this.method = method;
    }

    public MultiValue<String> getEntity() {
        return entity;
    }

    public void setEntity(MultiValue<String> entity) {
        this.entity = entity;
    }

    public MultiValue<String> getModule() {
        return module;
    }

    public void setModule(MultiValue<String> module) {
        this.module = module;
    }
}
