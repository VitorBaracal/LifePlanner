package api.lifeplanner.modules.endpoints.usr.userFunction.post.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.base.BaseRequest;

import java.util.List;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Description: HTTP request DTO for POST UserFunction (Usr). Extends BaseRequest; carries the payload to create User–Function links.
 */

public class RequestPostUserFunction extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the user to be related to the functions."
    )
    private Long user;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.FUNCTIONS,
        type = EnumTypeData.ARRAY,
        required = true,
        length = 0,
        description = "List of function ids to be related to the user."
    )
    private List<Long> functions;

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public List<Long> getFunctions() {
        return functions;
    }

    public void setFunctions(List<Long> functions) {
        this.functions = functions;
    }
}
