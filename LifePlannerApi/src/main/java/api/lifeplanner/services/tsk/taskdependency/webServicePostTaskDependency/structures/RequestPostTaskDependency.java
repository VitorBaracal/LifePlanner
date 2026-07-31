package api.lifeplanner.services.tsk.taskdependency.webServicePostTaskDependency.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskDependencyType;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: HTTP request DTO for POST TaskDependency (Tsk). Creates a directed link between two tasks.
 */

public class RequestPostTaskDependency extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ORIGIN_TASK_ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Origin task id (parent)."
    )
    private Long originTaskId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TARGET_TASK_ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Target task id (child)."
    )
    private Long targetTaskId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TYPE,
        type = EnumTypeData.ENUM,
        required = true,
        enumClass = EnumTaskDependencyType.class,
        length = 0,
        description = "Dependency type (CHILDREN)."
    )
    private String type;

    public Long getOriginTaskId() {
        return originTaskId;
    }

    public void setOriginTaskId(Long originTaskId) {
        this.originTaskId = originTaskId;
    }

    public Long getTargetTaskId() {
        return targetTaskId;
    }

    public void setTargetTaskId(Long targetTaskId) {
        this.targetTaskId = targetTaskId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
