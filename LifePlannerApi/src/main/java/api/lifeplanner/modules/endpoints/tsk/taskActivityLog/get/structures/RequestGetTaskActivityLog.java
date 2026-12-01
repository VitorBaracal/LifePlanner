package api.lifeplanner.modules.endpoints.tsk.taskActivityLog.get.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumFieldVisibility;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskActivityAction;
import api.lifeplanner.shared.structures.filters.BaseFilters;
import api.lifeplanner.shared.structures.filters.MultiValue;

/**
 * Created at: 22/11/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskActivityLog
 * Description: HTTP request DTO for GET TaskActivityLog (Tsk). {@code task} is required to scope the timeline.
 */

public class RequestGetTaskActivityLog extends BaseFilters {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by activity log id."
    )
    private MultiValue<Long> id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TASK,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Required filter by task id (timeline owner)."
    )
    private MultiValue<Long> task;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by actor user id (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private MultiValue<Long> user;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ACTION,
        type = EnumTypeData.ENUM,
        enumClass = EnumTaskActivityAction.class,
        required = false,
        length = 40,
        description = "Optional filter by activity action."
    )
    private MultiValue<String> action;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ENTITY,
        type = EnumTypeData.ENUM,
        enumClass = EnumEntity.class,
        required = false,
        length = 40,
        description = "Optional filter by affected entity type."
    )
    private MultiValue<String> entity;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.OBJECT_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by affected object id."
    )
    private MultiValue<Long> objectId;

    public MultiValue<Long> getId() {
        return id;
    }

    public void setId(MultiValue<Long> id) {
        this.id = id;
    }

    public MultiValue<Long> getTask() {
        return task;
    }

    public void setTask(MultiValue<Long> task) {
        this.task = task;
    }

    public MultiValue<Long> getUser() {
        return user;
    }

    public void setUser(MultiValue<Long> user) {
        this.user = user;
    }

    public MultiValue<String> getAction() {
        return action;
    }

    public void setAction(MultiValue<String> action) {
        this.action = action;
    }

    public MultiValue<String> getEntity() {
        return entity;
    }

    public void setEntity(MultiValue<String> entity) {
        this.entity = entity;
    }

    public MultiValue<Long> getObjectId() {
        return objectId;
    }

    public void setObjectId(MultiValue<Long> objectId) {
        this.objectId = objectId;
    }
}
