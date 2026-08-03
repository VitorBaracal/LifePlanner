package api.lifeplanner.services.usr.user.webServiceGetUser.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.usr.EnumUserPlan;
import api.lifeplanner.models.enums.modules.usr.EnumUserRole;
import api.lifeplanner.models.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.models.structures.filters.BaseFilters;
import api.lifeplanner.models.structures.filters.MultiValue;

/**
 * Created at: 06/03/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: User
 * Description: HTTP request DTO for GET User (Usr). Extends {@link BaseFilters}; carries optional filter fields and pagination for listing User records.
 */

public class RequestGetUser extends BaseFilters {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by user id."
    )
    private MultiValue<Long> id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 120,
        description = "Optional filter by user name."
    )
    private MultiValue<String> name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USERNAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 60,
        description = "Optional filter by username."
    )
    private MultiValue<String> username;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CPF,
        type = EnumTypeData.STRING,
        required = false,
        length = 14,
        description = "Optional filter by cpf."
    )
    private MultiValue<String> cpf;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CNPJ,
        type = EnumTypeData.STRING,
        required = false,
        length = 18,
        description = "Optional filter by cnpj."
    )
    private MultiValue<String> cnpj;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.EMAIL,
        type = EnumTypeData.STRING,
        required = false,
        length = 150,
        description = "Optional filter by email address."
    )
    private MultiValue<String> email;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        enumClass = EnumUserStatus.class,
        required = false,
        length = 20,
        description = "Optional filter by user status."
    )
    private MultiValue<String> status;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ROLE,
        type = EnumTypeData.ENUM,
        enumClass = EnumUserRole.class,
        required = false,
        length = 20,
        description = "Optional filter by user role."
    )
    private MultiValue<String> role;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.PLAN,
        type = EnumTypeData.ENUM,
        enumClass = EnumUserPlan.class,
        required = false,
        length = 20,
        description = "Optional filter by user plan type."
    )
    private MultiValue<String> plan;

    public MultiValue<Long> getId() {
        return id;
    }

    public void setId(MultiValue<Long> id) {
        this.id = id;
    }

    public MultiValue<String> getName() {
        return name;
    }

    public void setName(MultiValue<String> name) {
        this.name = name;
    }

    public MultiValue<String> getUsername() {
        return username;
    }

    public void setUsername(MultiValue<String> username) {
        this.username = username;
    }

    public MultiValue<String> getCpf() {
        return cpf;
    }

    public void setCpf(MultiValue<String> cpf) {
        this.cpf = cpf;
    }

    public MultiValue<String> getCnpj() {
        return cnpj;
    }

    public void setCnpj(MultiValue<String> cnpj) {
        this.cnpj = cnpj;
    }

    public MultiValue<String> getEmail() {
        return email;
    }

    public void setEmail(MultiValue<String> email) {
        this.email = email;
    }

    public MultiValue<String> getStatus() {
        return status;
    }

    public void setStatus(MultiValue<String> status) {
        this.status = status;
    }

    public MultiValue<String> getRole() {
        return role;
    }

    public void setRole(MultiValue<String> role) {
        this.role = role;
    }

    public MultiValue<String> getPlan() {
        return plan;
    }

    public void setPlan(MultiValue<String> plan) {
        this.plan = plan;
    }
}
