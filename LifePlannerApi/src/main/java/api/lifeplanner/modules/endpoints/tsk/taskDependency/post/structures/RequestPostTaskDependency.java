package api.lifeplanner.modules.endpoints.tsk.taskDependency.post.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskDependencyType;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: HTTP request DTO for POST TaskDependency (Tsk). Creates a directed link between two tasks.
 */

public class RequestPostTaskDependency extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ORIGIN_TASK,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Origin task id (parent)."
    )
    private Long originTask;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TARGET_TASK,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Target task id (child)."
    )
    private Long targetTask;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TYPE,
        type = EnumTypeData.ENUM,
        required = true,
        enumClass = EnumTaskDependencyType.class,
        length = 0,
        description = "Dependency type (CHILDREN)."
    )
    private String type;

    public Long getOriginTask() {
        return originTask;
    }

    public void setOriginTask(Long originTask) {
        this.originTask = originTask;
    }

    public Long getTargetTask() {
        return targetTask;
    }

    public void setTargetTask(Long targetTask) {
        this.targetTask = targetTask;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
