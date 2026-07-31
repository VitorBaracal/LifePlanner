package api.lifeplanner.services.tsk.taskdependency.webServiceGetTaskDependency.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumFieldVisibility;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskDependencyType;
import api.lifeplanner.models.structures.filters.BaseFilters;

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
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by user who created the link (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private Long userId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ORIGIN_TASK_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by origin task id."
    )
    private Long originTaskId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TARGET_TASK_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by target task id."
    )
    private Long targetTaskId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TYPE,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumTaskDependencyType.class,
        length = 0,
        description = "Optional filter by dependency type."
    )
    private String type;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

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
