package api.lifeplanner.modules.endpoints.tsk.taskDependency.get.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumFieldVisibility;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskDependencyType;
import api.lifeplanner.shared.structures.filters.BaseFilters;
import api.lifeplanner.shared.structures.filters.MultiValue;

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
        fieldName = EnumTypeField.USER,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by user who created the link (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private MultiValue<Long> user;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ORIGIN_TASK,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by origin task id."
    )
    private MultiValue<Long> originTask;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TARGET_TASK,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by target task id."
    )
    private MultiValue<Long> targetTask;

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

    public MultiValue<Long> getUser() {
        return user;
    }

    public void setUser(MultiValue<Long> user) {
        this.user = user;
    }

    public MultiValue<Long> getOriginTask() {
        return originTask;
    }

    public void setOriginTask(MultiValue<Long> originTask) {
        this.originTask = originTask;
    }

    public MultiValue<Long> getTargetTask() {
        return targetTask;
    }

    public void setTargetTask(MultiValue<Long> targetTask) {
        this.targetTask = targetTask;
    }

    public MultiValue<String> getType() {
        return type;
    }

    public void setType(MultiValue<String> type) {
        this.type = type;
    }
}
