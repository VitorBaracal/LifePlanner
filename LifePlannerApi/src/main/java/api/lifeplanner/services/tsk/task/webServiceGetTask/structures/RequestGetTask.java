package api.lifeplanner.services.tsk.task.webServiceGetTask.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumFieldVisibility;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.models.structures.filters.BaseFilters;
import api.lifeplanner.models.structures.filters.MultiValue;

/**
 * Created at: 05/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: HTTP request DTO for GET Task (Tsk). Extends {@link BaseFilters}; carries optional filter fields and pagination for listing Task records.
 */

public class RequestGetTask extends BaseFilters {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by task id."
    )
    private MultiValue<Long> id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by owner user id (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private MultiValue<Long> userId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.GROUP_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by group id (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private MultiValue<Long> groupId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.SPRINT_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by sprint id."
    )
    private MultiValue<Long> sprintId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TITLE,
        type = EnumTypeData.STRING,
        required = false,
        length = 200,
        description = "Optional filter by task title (partial match, case-insensitive)."
    )
    private MultiValue<String> title;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumTaskStatus.class,
        length = 0,
        description = "Optional filter by task status."
    )
    private MultiValue<String> status;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.PRIORITY,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumTaskPriority.class,
        length = 0,
        description = "Optional filter by task priority."
    )
    private MultiValue<String> priority;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.START_DATE,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional filter by start date (minimum value, ISO 8601)."
    )
    private String startDate;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.DUE_DATE,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional filter by due date (minimum value, ISO 8601)."
    )
    private String dueDate;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.COMPLETED_AT,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional filter by completion time (minimum value, ISO 8601)."
    )
    private String completedAt;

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

    public MultiValue<Long> getGroupId() {
        return groupId;
    }

    public void setGroupId(MultiValue<Long> groupId) {
        this.groupId = groupId;
    }

    public MultiValue<Long> getSprintId() {
        return sprintId;
    }

    public void setSprintId(MultiValue<Long> sprintId) {
        this.sprintId = sprintId;
    }

    public MultiValue<String> getTitle() {
        return title;
    }

    public void setTitle(MultiValue<String> title) {
        this.title = title;
    }

    public MultiValue<String> getStatus() {
        return status;
    }

    public void setStatus(MultiValue<String> status) {
        this.status = status;
    }

    public MultiValue<String> getPriority() {
        return priority;
    }

    public void setPriority(MultiValue<String> priority) {
        this.priority = priority;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(String completedAt) {
        this.completedAt = completedAt;
    }
}
