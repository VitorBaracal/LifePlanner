package api.lifeplanner.services.usr.user.webServiceDeleteUser.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimar├úes TI
 * Module: Usr
 * Entity: User
 * Description: HTTP request DTO for DELETE User (Usr). Extends BaseRequest; carries the identifiers required to delete a User.
 */

public class RequestDeleteUser extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Unique identifier of the user to be deleted."
    )
    private Long id;

    /**
     * Getters and Setters
     */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
