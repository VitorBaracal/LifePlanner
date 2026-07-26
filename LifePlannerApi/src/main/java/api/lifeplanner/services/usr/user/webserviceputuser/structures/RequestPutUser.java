package api.lifeplanner.services.usr.user.webserviceputuser.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.usr.EnumUserPlan;
import api.lifeplanner.models.enums.modules.usr.EnumUserRole;
import api.lifeplanner.models.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimar├úes TI
 * Module: Usr
 * Entity: User
 * Description: HTTP request DTO for PUT User (Usr). Extends BaseRequest; carries the payload to update a User.
 */

public class RequestPutUser extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Unique identifier of the user to be updated."
    )
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 120,
        description = "Optional field to update the user's name."
    )
    private String name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USERNAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 60,
        description = "Optional field to update the user's username."
    )
    private String username;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CPF,
        type = EnumTypeData.STRING,
        required = false,
        length = 14,
        description = "Optional field to update the user's cpf."
    )
    private String cpf;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CNPJ,
        type = EnumTypeData.STRING,
        required = false,
        length = 18,
        description = "Optional field to update the user's cnpj."
    )
    private String cnpj;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.EMAIL,
        type = EnumTypeData.STRING,
        required = false,
        length = 150,
        description = "Optional field to update the user's email address."
    )
    private String email;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.PASSWORD,
        type = EnumTypeData.STRING,
        required = false,
        length = 255,
        description = "Optional field to update the user's password (must meet security requirements)."
    )
    private String password;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        enumClass = EnumUserStatus.class,
        required = false,
        length = 20,
        description = "Optional field to update the user's status."
    )
    private String status;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ROLE,
        type = EnumTypeData.ENUM,
        enumClass = EnumUserRole.class,
        required = false,
        length = 20,
        description = "Optional field to update the user's role."
    )
    private String role;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.PLAN,
        type = EnumTypeData.ENUM,
        enumClass = EnumUserPlan.class,
        required = false,
        length = 20,
        description = "Optional field to update the user's plan type."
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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
