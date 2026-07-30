package api.lifeplanner.services.tsk.sprint.webServicePutSprint.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.tsk.EnumSprintPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumSprintStatus;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP request DTO for PUT Sprint (Tsk). Extends BaseRequest; carries the payload to update a Sprint.
 */

public class RequestPutSprint extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Unique identifier of the sprint to be updated."
    )
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 200,
        description = "Optional field to update the sprint's name."
    )
    private String name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.DESCRIPTION,
        type = EnumTypeData.STRING,
        required = false,
        length = 0,
        description = "Optional field to update the sprint's description."
    )
    private String description;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumSprintStatus.class,
        length = 0,
        description = "Optional field to update the sprint's status (FINISHED sets completion time)."
    )
    private String status;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.PRIORITY,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumSprintPriority.class,
        length = 0,
        description = "Optional field to update the sprint's priority."
    )
    private String priority;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.START_DATE,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional field to update the sprint's start date (ISO 8601)."
    )
    private String startDate;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.DUE_DATE,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional field to update the sprint's due date (ISO 8601)."
    )
    private String dueDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
