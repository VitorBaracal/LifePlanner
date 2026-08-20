package api.lifeplanner.modules.endpoints.tsk.task.post.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumFieldVisibility;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskPriority;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 13/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: HTTP request DTO for POST Task (Tsk). Extends BaseRequest; carries the payload to create a Task under a Sprint.
 */

public class RequestPostTask extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional owner user id when creating for another account (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private Long user;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.SPRINT,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Sprint id the new task belongs to."
    )
    private Long sprint;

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

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getSprint() {
        return sprint;
    }

    public void setSprint(Long sprint) {
        this.sprint = sprint;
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
