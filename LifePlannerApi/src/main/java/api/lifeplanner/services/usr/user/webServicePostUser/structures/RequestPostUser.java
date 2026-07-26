package api.lifeplanner.services.usr.user.webServicePostUser.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.structures.base.BaseRequest;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.api.EnumTypeData;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimar├úes TI
 * Module: Usr
 * Entity: User
 * Description: HTTP request DTO for POST User (Usr). Extends BaseRequest; carries the payload to create a User.
 */

public class RequestPostUser extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = true,
        length = 120,
        description = "Name of the user to be registered"
    )
    private String name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USERNAME,
        type = EnumTypeData.STRING,
        required = true,
        length = 60,
        description = "Username of the user to be registered"
    )
    private String username;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CPF,
        type = EnumTypeData.STRING,
        required = false,
        length = 14,
        description = "CPF of the user to be registered"
    )
    private String cpf;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CNPJ,
        type = EnumTypeData.STRING,
        required = false,
        length = 18,
        description = "CNPJ of the user to be registered"
    )
    private String cnpj;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.EMAIL,
        type = EnumTypeData.STRING,
        required = true,
        length = 150,
        description = "Email of the user to be registered"
    )
    private String email;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.PASSWORD,
        type = EnumTypeData.STRING,
        required = true,
        length = 255,
        description = "Password of the user to be registered"
    )
    private String password;

    /**
     * Getters and Setters
     */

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
}
