package api.lifeplanner.modules.endpoints.sys.function.post.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Function
 * Description: HTTP request DTO for POST Function (Sys). Optional code scopes sync to one catalog entry; omit to sync all mapper definitions.
 */

public class RequestPostFunction extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CODE,
        type = EnumTypeData.STRING,
        required = false,
        length = 80,
        description = "Optional function code to sync a single catalog entry (e.g. getTask). Omit to sync all definitions."
    )
    private String code;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
