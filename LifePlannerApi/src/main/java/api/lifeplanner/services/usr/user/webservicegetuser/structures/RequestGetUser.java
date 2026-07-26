package api.lifeplanner.services.usr.user.webservicegetuser.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.usr.EnumUserPlan;
import api.lifeplanner.models.enums.modules.usr.EnumUserRole;
import api.lifeplanner.models.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.models.structures.filters.BaseFilters;

/**
 * Created at: 06/03/2026
 * Author: Vitor Guimar├úes TI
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
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 120,
        description = "Optional filter by user name."
    )
    private String name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USERNAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 60,
        description = "Optional filter by username."
    )
    private String username;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CPF,
        type = EnumTypeData.STRING,
        required = false,
        length = 14,
        description = "Optional filter by cpf."
    )
    private String cpf;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CNPJ,
        type = EnumTypeData.STRING,
        required = false,
        length = 18,
        description = "Optional filter by cnpj."
    )
    private String cnpj;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.EMAIL,
        type = EnumTypeData.STRING,
        required = false,
        length = 150,
        description = "Optional filter by email address."
    )
    private String email;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        enumClass = EnumUserStatus.class,
        required = false,
        length = 20,
        description = "Optional filter by user status."
    )
    private String status;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ROLE,
        type = EnumTypeData.ENUM,
        enumClass = EnumUserRole.class,
        required = false,
        length = 20,
        description = "Optional filter by user role."
    )
    private String role;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.PLAN,
        type = EnumTypeData.ENUM,
        enumClass = EnumUserPlan.class,
        required = false,
        length = 20,
        description = "Optional filter by user plan type."
    )
    private String plan;

    /**
     * Getters and Setters
     */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }
}
