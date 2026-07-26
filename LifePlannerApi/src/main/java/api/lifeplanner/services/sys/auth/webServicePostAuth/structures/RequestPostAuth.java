package api.lifeplanner.services.sys.auth.webServicePostAuth.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Description: HTTP request DTO for POST Auth (Sys). Requires email and password.
 */

public class RequestPostAuth extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.EMAIL,
        type = EnumTypeData.STRING,
        required = true,
        length = 150,
        description = "Email used to sign in"
    )
    private String email;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.PASSWORD,
        type = EnumTypeData.STRING,
        required = true,
        length = 255,
        description = "Account password"
    )
    private String password;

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
