package api.lifeplanner.modules.endpoints.sys.auth.post.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.base.BaseRequest;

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
