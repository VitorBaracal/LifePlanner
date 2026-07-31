package api.lifeplanner.services.tsk.taskdependency.webServiceDeleteTaskDependency.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: HTTP request DTO for DELETE TaskDependency (Tsk).
 */

public class RequestDeleteTaskDependency extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Unique identifier of the task dependency to be deleted."
    )
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
