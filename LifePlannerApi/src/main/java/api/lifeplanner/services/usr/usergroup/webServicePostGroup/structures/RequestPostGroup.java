package api.lifeplanner.services.usr.usergroup.webServicePostGroup.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP request DTO for POST Group (Usr). Extends {@link BaseRequest}; carries the payload to create a Group. The caller is automatically registered as OWNER. Requires ENTERPRISE plan.
 */

public class RequestPostGroup extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = true,
        length = 200,
        description = "Name of the group to be created."
    )
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
