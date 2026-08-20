package api.lifeplanner.modules.endpoints.tsk.taskRecurrence.put.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskRecurrenceInterval;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: HTTP request DTO for PUT TaskRecurrence (Tsk). Updates mutable series rule fields.
 */

public class RequestPutTaskRecurrence extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Recurrence series id to update."
    )
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.INTERVAL_UNIT,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumTaskRecurrenceInterval.class,
        length = 0,
        description = "Optional interval unit update."
    )
    private String intervalUnit;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.INTERVAL_VALUE,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 10,
        description = "Optional interval value update."
    )
    private Integer intervalValue;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ENDS_AT,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional series end timestamp (ISO 8601). Send empty string to clear."
    )
    private String endsAt;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.INCLUDE_CHILDREN,
        type = EnumTypeData.BOOLEAN,
        required = false,
        length = 0,
        description = "Optional includeChildren update."
    )
    private Boolean includeChildren;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.HORIZON,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 10,
        description = "Optional horizon update (1-12)."
    )
    private Integer horizon;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ACTIVE,
        type = EnumTypeData.BOOLEAN,
        required = false,
        length = 0,
        description = "Optional active flag (false pauses spawning)."
    )
    private Boolean active;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIntervalUnit() {
        return intervalUnit;
    }

    public void setIntervalUnit(String intervalUnit) {
        this.intervalUnit = intervalUnit;
    }

    public Integer getIntervalValue() {
        return intervalValue;
    }

    public void setIntervalValue(Integer intervalValue) {
        this.intervalValue = intervalValue;
    }

    public String getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(String endsAt) {
        this.endsAt = endsAt;
    }

    public Boolean getIncludeChildren() {
        return includeChildren;
    }

    public void setIncludeChildren(Boolean includeChildren) {
        this.includeChildren = includeChildren;
    }

    public Integer getHorizon() {
        return horizon;
    }

    public void setHorizon(Integer horizon) {
        this.horizon = horizon;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}