package api.lifeplanner.services.tsk.sprint.webServicePostSprint.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumFieldVisibility;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.tsk.EnumSprintPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumSprintStatus;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP request DTO for POST Sprint (Tsk). Extends BaseRequest; carries the payload to create a Sprint.
 */

public class RequestPostSprint extends BaseRequest {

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
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = true,
        length = 200,
        description = "Title of the sprint to be created."
    )
    private String name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.DESCRIPTION,
        type = EnumTypeData.STRING,
        required = true,
        length = 0,
        description = "Full description of the sprint to be created."
    )
    private String description;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumSprintStatus.class,
        length = 0,
        description = "Initial sprint status; defaults when omitted."
    )
    private String status;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.PRIORITY,
        type = EnumTypeData.ENUM,
        required = true,
        enumClass = EnumSprintPriority.class,
        length = 0,
        description = "Priority of the sprint to be created."
    )
    private String priority;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.START_DATE,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Sprint start date (ISO 8601)."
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
