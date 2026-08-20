package api.lifeplanner.modules.endpoints.tsk.taskRecurrence.post.structures;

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
 * Description: HTTP request DTO for POST TaskRecurrence (Tsk). Attaches a recurrence series to an existing mother task.
 */

public class RequestPostTaskRecurrence extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TASK,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Mother task id that anchors the series."
    )
    private Long task;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.INTERVAL_UNIT,
        type = EnumTypeData.ENUM,
        required = true,
        enumClass = EnumTaskRecurrenceInterval.class,
        length = 0,
        description = "Recurrence interval unit."
    )
    private String intervalUnit;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.INTERVAL_VALUE,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 10,
        description = "Interval multiplier (default 1)."
    )
    private Integer intervalValue;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ENDS_AT,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional series end timestamp (ISO 8601). Null means infinite."
    )
    private String endsAt;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.INCLUDE_CHILDREN,
        type = EnumTypeData.BOOLEAN,
        required = false,
        length = 0,
        description = "Whether to clone CHILDREN subtree when spawning occurrences (default false)."
    )
    private Boolean includeChildren;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.HORIZON,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 10,
        description = "How many open root occurrences to keep materialized (default 2, max 12)."
    )
    private Integer horizon;

    public Long getTask() {
        return task;
    }

    public void setTask(Long task) {
        this.task = task;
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
}