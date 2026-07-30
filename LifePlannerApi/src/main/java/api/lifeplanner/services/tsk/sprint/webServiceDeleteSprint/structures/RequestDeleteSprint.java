package api.lifeplanner.services.tsk.sprint.webServiceDeleteSprint.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP request DTO for DELETE Sprint (Tsk). Extends BaseRequest; carries the identifiers and fields required to delete a Sprint.
 */

public class RequestDeleteSprint extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Unique identifier of the sprint to be deleted."
    )
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
