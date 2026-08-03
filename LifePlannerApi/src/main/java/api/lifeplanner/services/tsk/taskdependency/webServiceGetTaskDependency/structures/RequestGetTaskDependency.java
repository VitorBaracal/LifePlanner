package api.lifeplanner.services.tsk.taskdependency.webServiceGetTaskDependency.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumFieldVisibility;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskDependencyType;
import api.lifeplanner.models.structures.filters.BaseFilters;
import api.lifeplanner.models.structures.filters.MultiValue;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: HTTP request DTO for GET TaskDependency (Tsk). Optional filters and pagination.
 */

public class RequestGetTaskDependency extends BaseFilters {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by dependency id."
    )
    private MultiValue<Long> id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by user who created the link (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private MultiValue<Long> userId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ORIGIN_TASK_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by origin task id."
    )
    private MultiValue<Long> originTaskId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TARGET_TASK_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by target task id."
    )
    private MultiValue<Long> targetTaskId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TYPE,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumTaskDependencyType.class,
        length = 0,
        description = "Optional filter by dependency type."
    )
    private MultiValue<String> type;

    public MultiValue<Long> getId() {
        return id;
    }

    public void setId(MultiValue<Long> id) {
        this.id = id;
    }

    public MultiValue<Long> getUserId() {
        return userId;
    }

    public void setUserId(MultiValue<Long> userId) {
        this.userId = userId;
    }

    public MultiValue<Long> getOriginTaskId() {
        return originTaskId;
    }

    public void setOriginTaskId(MultiValue<Long> originTaskId) {
        this.originTaskId = originTaskId;
    }

    public MultiValue<Long> getTargetTaskId() {
        return targetTaskId;
    }

    public void setTargetTaskId(MultiValue<Long> targetTaskId) {
        this.targetTaskId = targetTaskId;
    }

    public MultiValue<String> getType() {
        return type;
    }

    public void setType(MultiValue<String> type) {
        this.type = type;
    }
}
