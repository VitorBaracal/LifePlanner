package api.lifeplanner.services.tsk.task.webServicePostTask.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumFieldVisibility;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 13/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: HTTP request DTO for POST Task (Tsk). Extends BaseRequest; carries the payload to create a Task under a Sprint.
 */

public class RequestPostTask extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional owner user id when creating for another account (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private Long userId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.SPRINT_ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Sprint id the new task belongs to."
    )
    private Long sprintId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TITLE,
        type = EnumTypeData.STRING,
        required = true,
        length = 200,
        description = "Title of the task to be created."
    )
    private String title;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.DESCRIPTION,
        type = EnumTypeData.STRING,
        required = false,
        length = 0,
        description = "Optional full description of the task."
    )
    private String description;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumTaskStatus.class,
        length = 0,
        description = "Initial task status; defaults when omitted."
    )
    private String status;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.PRIORITY,
        type = EnumTypeData.ENUM,
        required = true,
        enumClass = EnumTaskPriority.class,
        length = 0,
        description = "Priority of the task to be created."
    )
    private String priority;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.START_DATE,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Task start date (ISO 8601)."
    )
    private String startDate;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.DUE_DATE,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Target due date (ISO 8601)."
    )
    private String dueDate;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getSprintId() {
        return sprintId;
    }

    public void setSprintId(Long sprintId) {
        this.sprintId = sprintId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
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
}
